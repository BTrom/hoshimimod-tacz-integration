package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.other.IThirdPersonAnimation;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.other.ThirdPersonManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IAttachment;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IGun;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.ClientIndexManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.GunDisplayInstance;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.index.*;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.crafting.GunSmithTableRecipe;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.CommonAssetsManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.index.*;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.util.VariantHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class TimelessAPI {
    @OnlyIn(Dist.CLIENT)
    public static Optional<GunDisplayInstance> getGunDisplay(ItemStack stack) {
        if (stack.getItem() instanceof IGun iGun) {
            ResourceLocation gunId = iGun.getGunId(stack);
            if (getCommonGunIndex(gunId).isEmpty()) {
                return Optional.empty();
            }
            ResourceLocation displayId = iGun.getGunDisplayId(stack);
            if (displayId.equals(DefaultAssets.DEFAULT_GUN_DISPLAY_ID)) {
                return getClientGunIndex(gunId).map(ClientGunIndex::getDefaultDisplay);
            } else {
                return getGunDisplay(displayId, gunId);
            }
        }
        return Optional.empty();
    }

    @OnlyIn(Dist.CLIENT)
    public static Optional<ClientGunIndex> getClientGunIndex(ResourceLocation gunId) {
        return Optional.ofNullable(ClientIndexManager.GUN_INDEX.get(gunId));
    }

    @OnlyIn(Dist.CLIENT)
    public static Optional<GunDisplayInstance> getGunDisplay(ResourceLocation displayId, ResourceLocation fallbackGunId) {
        if (displayId == null || displayId.equals(DefaultAssets.DEFAULT_GUN_DISPLAY_ID)) {
            return getClientGunIndex(fallbackGunId).map(ClientGunIndex::getDefaultDisplay);
        }

        GunDisplayInstance instance = ClientIndexManager.getOrCreateGunDisplay(displayId);
        if (instance == null) {
            return getClientGunIndex(fallbackGunId).map(ClientGunIndex::getDefaultDisplay);
        }
        return Optional.of(instance);
    }

    @OnlyIn(Dist.CLIENT)
    public static Optional<ClientAttachmentIndex> getClientAttachmentIndex(ResourceLocation attachmentId) {
        return Optional.ofNullable(ClientIndexManager.ATTACHMENT_INDEX.get(attachmentId));
    }

    @OnlyIn(Dist.CLIENT)
    public static Optional<ClientAttachmentVariantIndex> getClientAttachmentVariantIndex(ItemStack attachment) {
        ResourceLocation variantId = VariantHelper.getVariant(attachment);
        if (variantId == null) {
            return Optional.empty();
        }
        IAttachment iAttachment = IAttachment.getIAttachmentOrNull(attachment);
        if (iAttachment == null) {
            return Optional.empty();
        }
        ResourceLocation attachmentId = iAttachment.getAttachmentId(attachment);
        boolean valid = getCommonAttachmentVariantIndex(variantId)
                .map(index -> index.appliesTo(attachmentId))
                .orElse(false);
        if (!valid) {
            return Optional.empty();
        }
        return Optional.ofNullable(ClientIndexManager.ATTACHMENT_VARIANT_INDEX.get(variantId));
    }

    @OnlyIn(Dist.CLIENT)
    public static Optional<ClientAttachmentVariantIndex> getClientAttachmentVariantIndex(ResourceLocation variantId) {
        return Optional.ofNullable(ClientIndexManager.ATTACHMENT_VARIANT_INDEX.get(variantId));
    }

    @OnlyIn(Dist.CLIENT)
    public static Optional<ClientSlotAdapterIndex> getClientSlotAdapterIndex(ResourceLocation adapterId) {
        return Optional.ofNullable(ClientIndexManager.SLOT_ADAPTER_INDEX.get(adapterId));
    }

    @OnlyIn(Dist.CLIENT)
    public static Optional<ClientAmmoIndex> getClientAmmoIndex(ResourceLocation ammoId) {
        return Optional.ofNullable(ClientIndexManager.AMMO_INDEX.get(ammoId));
    }

    @OnlyIn(Dist.CLIENT)
    public static Optional<ClientBlockIndex> getClientBlockIndex(ResourceLocation blockId) {
        return Optional.ofNullable(ClientIndexManager.BLOCK_INDEX.get(blockId));
    }

    @OnlyIn(Dist.CLIENT)
    public static Set<Map.Entry<ResourceLocation, ClientGunIndex>> getAllClientGunIndex() {
        return ClientIndexManager.getAllGuns();
    }

    @OnlyIn(Dist.CLIENT)
    public static Set<Map.Entry<ResourceLocation, ClientAmmoIndex>> getAllClientAmmoIndex() {
        return ClientIndexManager.getAllAmmo();
    }

    @OnlyIn(Dist.CLIENT)
    public static Set<Map.Entry<ResourceLocation, ClientAttachmentIndex>> getAllClientAttachmentIndex() {
        return ClientIndexManager.getAllAttachments();
    }

    @OnlyIn(Dist.CLIENT)
    public static Set<Map.Entry<ResourceLocation, ClientAttachmentVariantIndex>> getAllClientAttachmentVariantIndex() {
        return ClientIndexManager.getAllAttachmentVariants();
    }

    @OnlyIn(Dist.CLIENT)
    public static Set<Map.Entry<ResourceLocation, ClientSlotAdapterIndex>> getAllClientSlotAdapterIndex() {
        return ClientIndexManager.getAllSlotAdapters();
    }

    public static Optional<CommonBlockIndex> getCommonBlockIndex(ResourceLocation blockId) {
        return Optional.ofNullable(CommonAssetsManager.get().getBlockIndex(blockId));
    }

    public static Optional<CommonGunIndex> getCommonGunIndex(ResourceLocation gunId) {
        return Optional.ofNullable(CommonAssetsManager.get().getGunIndex(gunId));
    }

    public static Optional<CommonAttachmentIndex> getCommonAttachmentIndex(ResourceLocation attachmentId) {
        return Optional.ofNullable(CommonAssetsManager.get().getAttachmentIndex(attachmentId));
    }

    public static Optional<CommonAttachmentVariantIndex> getCommonAttachmentVariantIndex(ResourceLocation variantId) {
        return Optional.ofNullable(CommonAssetsManager.get().getAttachmentVariantIndex(variantId));
    }

    public static Optional<CommonSlotAdapterIndex> getCommonSlotAdapterIndex(ResourceLocation adapterId) {
        return Optional.ofNullable(CommonAssetsManager.get().getSlotAdapterIndex(adapterId));
    }

    public static Optional<CommonAmmoIndex> getCommonAmmoIndex(ResourceLocation ammoId) {
        return Optional.ofNullable(CommonAssetsManager.get().getAmmoIndex(ammoId));
    }

    /**
     * @deprecated
     * <br/>
     *  {@link net.minecraft.world.item.crafting.RecipeManager#byKey(ResourceLocation)}{@link net.minecraft.world.item.crafting.RecipeManager#getAllRecipesFor(RecipeType)}
     */
    @Deprecated
    public static Optional<GunSmithTableRecipe> getRecipe(ResourceLocation recipeId) {
        return Optional.empty();
    }

    public static Set<Map.Entry<ResourceLocation, CommonBlockIndex>> getAllCommonBlockIndex() {
        return CommonAssetsManager.get().getAllBlocks();
    }

    public static Set<Map.Entry<ResourceLocation, CommonGunIndex>> getAllCommonGunIndex() {
        return CommonAssetsManager.get().getAllGuns();
    }

    public static Set<Map.Entry<ResourceLocation, CommonAmmoIndex>> getAllCommonAmmoIndex() {
        return CommonAssetsManager.get().getAllAmmos();
    }

    public static Set<Map.Entry<ResourceLocation, CommonAttachmentIndex>> getAllCommonAttachmentIndex() {
        return CommonAssetsManager.get().getAllAttachments();
    }

    public static Set<Map.Entry<ResourceLocation, CommonAttachmentVariantIndex>> getAllCommonAttachmentVariantIndex() {
        return CommonAssetsManager.get().getAllAttachmentVariants();
    }

    public static Set<Map.Entry<ResourceLocation, CommonSlotAdapterIndex>> getAllCommonSlotAdapterIndex() {
        return CommonAssetsManager.get().getAllSlotAdapters();
    }

    /**
     * @deprecated
     * <br/>
     *  {@link net.minecraft.world.item.crafting.RecipeManager#byKey(ResourceLocation)}{@link net.minecraft.world.item.crafting.RecipeManager#getAllRecipesFor(RecipeType)}
     */
    @Deprecated
    public static Map<ResourceLocation, GunSmithTableRecipe> getAllRecipes() {
        return Map.of();
    }

    public static void registerThirdPersonAnimation(String name, IThirdPersonAnimation animation) {
        ThirdPersonManager.register(name, animation);
    }
}
