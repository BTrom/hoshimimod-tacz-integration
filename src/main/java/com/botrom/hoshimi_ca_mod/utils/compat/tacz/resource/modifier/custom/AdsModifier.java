package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.custom;

import com.google.gson.annotations.SerializedName;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.GunProperties;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.modifier.CacheValue;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.modifier.IAttachmentModifier;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.modifier.JsonProperty;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.CommonAssetsManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.AttachmentCacheProperty;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.AttachmentPropertyManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.attachment.Modifier;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.gun.GunData;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.List;

public class AdsModifier implements IAttachmentModifier<Modifier, Float> {
    public static final String ID = GunProperties.ADS_TIME.name();

    @Override
    public String getId() {
        return ID;
    }

    @Override
    public String getOptionalFields() {
        return "ads_addend";
    }


    @Override
    @SuppressWarnings("deprecation")
    public JsonProperty<Modifier> readJson(String json) {
        Data data = CommonAssetsManager.GSON.fromJson(json, Data.class);
        Modifier ads = data.getAds();
        // 兼容旧版本写法
        if (ads == null) {
            ads = new Modifier();
            ads.setAddend(data.getAdsAddendTime());
        }
        return new AdsJsonProperty(ads);
    }

    @Override
    public CacheValue<Float> initCache(ItemStack gunItem, GunData gunData) {
        return new CacheValue<>(gunData.getAimTime());
    }

    @Override
    public void eval(List<Modifier> modifiers, CacheValue<Float> cache) {
        double eval = AttachmentPropertyManager.eval(modifiers, cache.getValue());
        cache.setValue((float) eval);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public List<DiagramsData> getPropertyDiagramsData(ItemStack gunItem, GunData gunData, AttachmentCacheProperty cacheProperty) {
        float aimTime = gunData.getAimTime();
        float modifiedAimTime = cacheProperty.<Float>getCache(AdsModifier.ID);
        float adsTimeModifier = modifiedAimTime - aimTime;

        double percent = Math.min(gunData.getAimTime() / 0.5, 1);
        double adsTimeModifierPercent = Math.min(adsTimeModifier / 0.5, 1);

        String titleKey = "gui.tacz.gun_refit.property_diagrams.ads";
        String positivelyString = String.format("%.2fs §c(+%.2f)", modifiedAimTime, adsTimeModifier);
        String negativelyString = String.format("%.2fs §a(%.2f)", modifiedAimTime, adsTimeModifier);
        String defaultString = String.format("%.2fs", modifiedAimTime);
        boolean positivelyBetter = false;

        DiagramsData diagramsData = new DiagramsData(percent, adsTimeModifierPercent, adsTimeModifier, titleKey, positivelyString, negativelyString, defaultString, positivelyBetter);
        return Collections.singletonList(diagramsData);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public int getDiagramsDataSize() {
        return 1;
    }

    public static class AdsJsonProperty extends JsonProperty<Modifier> {
        public AdsJsonProperty(Modifier value) {
            super(value);
        }

        @Override
        public void initComponents() {
            Modifier value = this.getValue();
            float adsAddendTime = 0;
            if (value != null) {
                // 传入默认值 0.2 进行测试，看看最终结果差值
                double eval = AttachmentPropertyManager.eval(value, 0.2);
                adsAddendTime = (float) (eval - 0.2);
            }
            // 添加文本提示
            if (adsAddendTime > 0) {
                components.add(Component.translatable("tooltip.tacz.attachment.ads.increase").withStyle(ChatFormatting.RED));
            } else if (adsAddendTime < 0) {
                components.add(Component.translatable("tooltip.tacz.attachment.ads.decrease").withStyle(ChatFormatting.GREEN));
            }
        }
    }

    public static class Data {
        @Nullable
        @SerializedName("ads")
        private Modifier ads;

        @SerializedName("ads_addend")
        @Deprecated
        private float adsAddendTime = 0;

        @Nullable
        public Modifier getAds() {
            return ads;
        }

        @Deprecated
        public float getAdsAddendTime() {
            return adsAddendTime;
        }
    }
}
