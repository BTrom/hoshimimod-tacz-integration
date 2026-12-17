package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.index;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.model.BedrockAttachmentModel;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.model.DisplayGunModelInstance;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.model.ExternalGunModel;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.ClientAssetLoadDispatcher;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.ClientAssetLoadTask;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.ClientAssetsManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.ExternalModelAssets;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.display.attachment.AttachmentDisplay;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.model.BedrockModelPOJO;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.index.CommonSlotAdapterIndex;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.SlotAdapterIndexPOJO;
import com.google.common.base.Preconditions;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class ClientSlotAdapterIndex {
    private final Object modelLoadLock = new Object();
    private Component name;
    private AttachmentDisplay display;
    private @Nullable BedrockAttachmentModel adapterModel;
    private @Nullable ResourceLocation modelTexture;

    private final ExternalModelAssets externalModels = new ExternalModelAssets();
    private final ClientAssetLoadTask<ExternalGunModel> externalModel = externalModels.add(
            () -> display.getModel(),
            this::bakeExternalModel,
            failure -> {
                HoshimiCulinaryMod.LOGGER.warn("Failed to bake SBM slot adapter model {}", display.getModel(), failure);
            }
    );

    private @Nullable Vector3f mountOffset;
    private volatile boolean modelsLoaded = false;
    private volatile boolean modelsLoadFailed = false;
    private volatile CompletableFuture<Void> warmUpTask = null;

    private ClientSlotAdapterIndex() {
    }

    public static ClientSlotAdapterIndex getInstance(CommonSlotAdapterIndex commonIndex) {
        ClientSlotAdapterIndex index = new ClientSlotAdapterIndex();
        SlotAdapterIndexPOJO pojo = commonIndex.getPojo();
        checkIndex(pojo, index);
        checkDisplay(pojo, index);
        return index;
    }

    private static void checkIndex(SlotAdapterIndexPOJO pojo, ClientSlotAdapterIndex index) {
        Preconditions.checkArgument(pojo != null, "index object file is empty");
        index.name = pojo.getName() == null ? Component.empty() : Component.translatable(pojo.getName());
    }

    private static void checkDisplay(SlotAdapterIndexPOJO pojo, ClientSlotAdapterIndex index) {
        ResourceLocation displayId = pojo.getDisplay();
        Preconditions.checkArgument(displayId != null, "index object missing display field");
        AttachmentDisplay display = ClientAssetsManager.INSTANCE.getSlotAdapterDisplay(displayId);
        Preconditions.checkArgument(display != null, "there is no corresponding display file");
        index.display = display;
        index.mountOffset = display.getMountOffset();
    }

    public void warmUp() {
        warmUpLegacyModels();
        externalModel.warmUp();
    }

    private void warmUpLegacyModels() {
        if (modelsLoaded || modelsLoadFailed || warmUpTask != null) {
            return;
        }
        synchronized (modelLoadLock) {
            if (modelsLoaded || modelsLoadFailed || warmUpTask != null) {
                return;
            }
            warmUpTask = CompletableFuture.runAsync(this::loadModelsIfNecessary, ClientAssetLoadDispatcher.executor());
            warmUpTask.whenComplete((unused, throwable) -> {
                if (throwable != null) {
                    handleModelsLoadFailure(throwable);
                }
            });
        }
    }

    private void ensureModelsLoaded() {
        if (modelsLoaded || modelsLoadFailed) {
            return;
        }
        CompletableFuture<Void> task = warmUpTask;
        if (task == null) {
            try {
                loadModelsIfNecessary();
            } catch (Throwable throwable) {
                handleModelsLoadFailure(throwable);
            }
            return;
        }
        try {
            task.join();
        } catch (CompletionException exception) {
            handleModelsLoadFailure(exception.getCause() == null ? exception : exception.getCause());
        }
    }

    private void loadModelsIfNecessary() {
        if (modelsLoaded) {
            return;
        }
        synchronized (modelLoadLock) {
            if (modelsLoaded) {
                return;
            }
            adapterModel = ClientAttachmentIndex.getOrLoadAttachmentModel(display.getModel());
            modelTexture = display.getTexture();
            modelsLoaded = true;
        }
    }

    private void handleModelsLoadFailure(Throwable throwable) {
        boolean shouldLog = false;
        synchronized (modelLoadLock) {
            if (!modelsLoaded) {
                shouldLog = !modelsLoadFailed;
                warmUpTask = null;
                modelsLoadFailed = true;
            }
        }
        if (shouldLog) {
            HoshimiCulinaryMod.LOGGER.warn("Failed to load slot adapter model {}", display.getModel(), throwable);
        }
    }

    public Component getName() {
        return name;
    }

    public @Nullable BedrockAttachmentModel getAdapterModel() {
        ensureModelsLoaded();
        return adapterModel;
    }

    public @Nullable ExternalGunModel getExternalModel() {
        return externalModel.getIfReady();
    }

    private @Nullable ExternalGunModel bakeExternalModel() {
        if (modelsLoadFailed) {
            return null;
        }

        try {
            loadModelsIfNecessary();
        } catch (RuntimeException failure) {
            handleModelsLoadFailure(failure);
            return null;
        }

        if (adapterModel == null || display.getModel() == null) {
            return null;
        }

        BedrockModelPOJO source = ClientAssetsManager.INSTANCE.getBedrockModelPOJO(display.getModel());
        if (source == null) {
            return null;
        }
        Set<String> hiddenTextBones = display.getTextShows() == null
                ? Set.of() : Set.copyOf(display.getTextShows().keySet());
        return ExternalGunModel.bake(source, hiddenTextBones, DisplayGunModelInstance.Kind.ATTACHMENT);
    }

    public ExternalModelAssets getExternalModels() {
        return externalModels;
    }

    public @Nullable ResourceLocation getModelTexture() {
        ensureModelsLoaded();
        return modelTexture;
    }

    public @Nullable Vector3f getMountOffset() {
        return mountOffset;
    }
}
