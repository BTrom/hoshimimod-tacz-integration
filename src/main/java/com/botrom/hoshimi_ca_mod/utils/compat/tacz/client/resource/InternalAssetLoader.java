package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource;

import com.botrom.hoshimi_ca_mod.utils.Utils;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.Animations;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.ObjectAnimation;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.model.bedrock.BedrockModel;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.animation.bedrock.BedrockAnimationFile;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.model.BedrockModelPOJO;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.model.BedrockVersion;
import com.google.common.collect.Maps;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Optional;
// 这个理论上已经不需要了
public class InternalAssetLoader {
    // 曳光弹模型
    public static final ResourceLocation DEFAULT_BULLET_TEXTURE = Utils.createResourceLocation("textures/entity/basic_bullet.png");
    public static final ResourceLocation DEFAULT_BULLET_MODEL = Utils.createResourceLocation("models/bedrock/basic_bullet.json");
    // 射击标靶车
    public static final ResourceLocation TARGET_MINECART_MODEL_LOCATION = Utils.createResourceLocation("models/bedrock/target_minecart.json");
    public static final ResourceLocation TARGET_MINECART_TEXTURE_LOCATION = Utils.createResourceLocation("textures/entity/target_minecart.png");
    public static final ResourceLocation ENTITY_EMPTY_TEXTURE = Utils.createResourceLocation("textures/entity/empty.png");
    // 射击标靶
    public static final ResourceLocation TARGET_MODEL_LOCATION = Utils.createResourceLocation("models/bedrock/target.json");
    public static final ResourceLocation TARGET_TEXTURE_LOCATION = Utils.createResourceLocation("textures/block/target.png");
    // 雕像
    public static final ResourceLocation STATUE_MODEL_LOCATION = Utils.createResourceLocation("models/bedrock/statue.json");
    public static final ResourceLocation STATUE_TEXTURE_LOCATION = Utils.createResourceLocation("textures/block/statue.png");
    // 改装台
    public static final ResourceLocation SMITH_TABLE_MODEL_LOCATION = Utils.createResourceLocation("models/bedrock/gun_smith_table.json");
    public static final ResourceLocation SMITH_TABLE_TEXTURE_LOCATION = Utils.createResourceLocation("textures/block/gun_smith_table.png");
    // 默认动画
    private static final ResourceLocation DEFAULT_PISTOL_ANIMATIONS_LOC = Utils.createResourceLocation("animations/pistol_default.animation.json");
    private static final ResourceLocation DEFAULT_RIFLE_ANIMATIONS_LOC = Utils.createResourceLocation("animations/rifle_default.animation.json");
    // 内部资源缓存
    private static final Map<ResourceLocation, BedrockModel> BEDROCK_MODELS = Maps.newHashMap();
    private static List<ObjectAnimation> defaultPistolAnimations;
    private static List<ObjectAnimation> defaultRifleAnimations;

    public static void onResourceReload() {
        // 加载默认动画文件
        BedrockAnimationFile pistolAnimationFile = loadAnimations(DEFAULT_PISTOL_ANIMATIONS_LOC);
        BedrockAnimationFile rifleAnimationFile = loadAnimations(DEFAULT_RIFLE_ANIMATIONS_LOC);
        defaultPistolAnimations = Animations.createAnimationFromBedrock(pistolAnimationFile);
        defaultRifleAnimations = Animations.createAnimationFromBedrock(rifleAnimationFile);

        // 加载代码直接调用的基岩版模型
        BEDROCK_MODELS.clear();
        loadBedrockModels(InternalAssetLoader.SMITH_TABLE_MODEL_LOCATION);
        loadBedrockModels(InternalAssetLoader.TARGET_MODEL_LOCATION);
        loadBedrockModels(InternalAssetLoader.TARGET_MINECART_MODEL_LOCATION);
        loadBedrockModels(InternalAssetLoader.DEFAULT_BULLET_MODEL);
        loadBedrockModels(InternalAssetLoader.STATUE_MODEL_LOCATION);
    }

    private static BedrockAnimationFile loadAnimations(ResourceLocation resourceLocation) {
        try (InputStream inputStream = Minecraft.getInstance().getResourceManager().open(resourceLocation)) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            JsonObject json = JsonParser.parseReader(bufferedReader).getAsJsonObject();
            return ClientAssetsManager.GSON.fromJson(json, BedrockAnimationFile.class);
        } catch (IOException | JsonSyntaxException | JsonIOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void loadBedrockModels(ResourceLocation location) {
        try (InputStream stream = Minecraft.getInstance().getResourceManager().open(location)) {
            BedrockModelPOJO pojo = ClientAssetsManager.GSON.fromJson(new InputStreamReader(stream, StandardCharsets.UTF_8), BedrockModelPOJO.class);
            BEDROCK_MODELS.put(location, new BedrockModel(pojo, BedrockVersion.NEW));
        } catch (IOException | JsonSyntaxException | JsonIOException e) {
            e.fillInStackTrace();
        }
    }

    public static List<ObjectAnimation> getDefaultPistolAnimations() {
        return defaultPistolAnimations;
    }

    public static List<ObjectAnimation> getDefaultRifleAnimations() {
        return defaultRifleAnimations;
    }

    public static Optional<BedrockModel> getBedrockModel(ResourceLocation location) {
        return Optional.ofNullable(BEDROCK_MODELS.get(location));
    }
}