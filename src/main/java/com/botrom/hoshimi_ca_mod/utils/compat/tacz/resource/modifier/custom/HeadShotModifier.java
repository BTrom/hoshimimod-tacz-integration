package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.custom;

import com.google.gson.annotations.SerializedName;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.GunProperties;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IGun;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.gun.FireMode;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.modifier.CacheValue;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.modifier.IAttachmentModifier;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.modifier.JsonProperty;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.config.sync.SyncConfig;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.CommonAssetsManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.AttachmentCacheProperty;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.AttachmentPropertyManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.attachment.Modifier;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.gun.BulletData;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.gun.ExtraDamage;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.gun.GunData;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.gun.GunFireModeAdjustData;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class HeadShotModifier implements IAttachmentModifier<Modifier, Float> {
    public static final String ID = GunProperties.HEADSHOT_MULTIPLIER.name();

    @Override
    public String getId() {
        return ID;
    }

    @Override
    public JsonProperty<Modifier> readJson(String json) {
        Data data = CommonAssetsManager.GSON.fromJson(json, Data.class);
        return new HeadShotJsonProperty(data.getHeadShot());
    }

    @Override
    public CacheValue<Float> initCache(ItemStack gunItem, GunData gunData) {
        // 必要数据获取
        IGun iGun = Objects.requireNonNull(IGun.getIGunOrNull(gunItem));
        FireMode fireMode = iGun.getFireMode(gunItem);
        BulletData bulletData = gunData.getBulletData();
        GunFireModeAdjustData fireModeAdjustData = gunData.getFireModeAdjustData(fireMode);

        // 额外伤害
        ExtraDamage extraDamage = bulletData.getExtraDamage();
        // 开火模式调整
        // 最终的 base
        float finalBase = extraDamage != null ? extraDamage.getHeadShotMultiplier() : 0;
        finalBase = fireModeAdjustData != null ? finalBase + fireModeAdjustData.getHeadShotMultiplier() : finalBase;
        finalBase *= SyncConfig.HEAD_SHOT_BASE_MULTIPLIER.get();
        return new CacheValue<>(finalBase);
    }

    @Override
    public void eval(List<Modifier> modifiers, CacheValue<Float> cache) {
        double eval = AttachmentPropertyManager.eval(modifiers, cache.getValue());
        cache.setValue((float) eval);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public List<DiagramsData> getPropertyDiagramsData(ItemStack gunItem, GunData gunData, AttachmentCacheProperty cacheProperty) {
        // 必要数据获取
        IGun iGun = Objects.requireNonNull(IGun.getIGunOrNull(gunItem));
        FireMode fireMode = iGun.getFireMode(gunItem);
        BulletData bulletData = gunData.getBulletData();
        GunFireModeAdjustData fireModeAdjustData = gunData.getFireModeAdjustData(fireMode);

        // 额外伤害
        ExtraDamage extraDamage = bulletData.getExtraDamage();
        // 开火模式调整
        // 最终的 base
        float finalBase = extraDamage != null ? extraDamage.getHeadShotMultiplier() : 0;
        finalBase = fireModeAdjustData != null ? finalBase + fireModeAdjustData.getHeadShotMultiplier() : finalBase;
        finalBase *= SyncConfig.HEAD_SHOT_BASE_MULTIPLIER.get();

        float modifiedValue = cacheProperty.<Float>getCache(HeadShotModifier.ID);
        float modifier = modifiedValue - finalBase;

        double percent = Mth.clamp(finalBase / 5.0, 0, 1);
        double modifierPercent = Mth.clamp(modifier / 5.0, 0, 1);

        String titleKey = "gui.tacz.gun_refit.property_diagrams.head_shot";
        String positivelyString = String.format("x%.2f §a(+%.2f)", modifiedValue, modifier);
        String negativelyString = String.format("x%.2f §c(%.2f)", modifiedValue, modifier);
        String defaultString = String.format("x%.2f", modifiedValue);
        boolean positivelyBetter = true;

        DiagramsData diagramsData = new DiagramsData(percent, modifierPercent, modifier, titleKey, positivelyString, negativelyString, defaultString, positivelyBetter);
        return Collections.singletonList(diagramsData);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public int getDiagramsDataSize() {
        return 1;
    }

    public static class HeadShotJsonProperty extends JsonProperty<Modifier> {
        public HeadShotJsonProperty(Modifier value) {
            super(value);
        }

        @Override
        public void initComponents() {
            Modifier value = this.getValue();
            if (value != null) {
                double eval = AttachmentPropertyManager.eval(value, 2);
                if (eval > 2) {
                    components.add(Component.translatable("tooltip.tacz.attachment.head_shot.increase").withStyle(ChatFormatting.GREEN));
                } else if (eval < 2) {
                    components.add(Component.translatable("tooltip.tacz.attachment.head_shot.decrease").withStyle(ChatFormatting.RED));
                }
            }
        }
    }

    public static class Data {
        @SerializedName("head_shot")
        @Nullable
        private Modifier headShot = null;

        @Nullable
        public Modifier getHeadShot() {
            return headShot;
        }
    }
}
