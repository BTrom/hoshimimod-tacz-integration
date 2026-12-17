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

public class WeightModifier implements IAttachmentModifier<Modifier, Float> {
    public static final String ID = GunProperties.WEIGHT.name();

    @Override
    public String getId() {
        return ID;
    }

    @Override
    @SuppressWarnings("deprecation")
    public JsonProperty<Modifier> readJson(String json) {
        Data data = CommonAssetsManager.GSON.fromJson(json, Data.class);
        Modifier weightModifier = data.getWeightModifier();
        // 兼容旧版本写法
        if (weightModifier == null) {
            weightModifier = new Modifier();
            weightModifier.setAddend(data.getWeightAddend());
        }
        return new WeightJsonProperty(weightModifier);
    }

    @Override
    public CacheValue<Float> initCache(ItemStack gunItem, GunData gunData) {
        return new CacheValue<>(gunData.getWeight());
    }

    @Override
    public void eval(List<Modifier> modifiers, CacheValue<Float> cache) {
        double eval = AttachmentPropertyManager.eval(modifiers, cache.getValue());
        cache.setValue((float) eval);
    }

    @Override
    public String getOptionalFields() {
        return "weight";
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public List<DiagramsData> getPropertyDiagramsData(ItemStack gunItem, GunData gunData, AttachmentCacheProperty cacheProperty) {
        float weight = gunData.getWeight() ;
        float modifiedValue = cacheProperty.<Float>getCache(WeightModifier.ID);
        float modifier = modifiedValue - weight;

        double percent = Math.min(weight / 20.0, 1);
        double modifierPercent = Math.min(modifier / 20.0, 1);

        String titleKey = "gui.tacz.gun_refit.property_diagrams.weight";
        String positivelyString = String.format("%.2fkg §c(+%.2f)", modifiedValue, modifier);
        String negativelyString = String.format("%.2fkg §a(%.2f)", modifiedValue, modifier);
        String defaultString = String.format("%.2fkg", modifiedValue);
        boolean positivelyBetter = false;

        DiagramsData diagramsData = new DiagramsData(percent, modifierPercent, modifier, titleKey, positivelyString, negativelyString, defaultString, positivelyBetter);
        return Collections.singletonList(diagramsData);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public int getDiagramsDataSize() {
        return 1;
    }

    public static class WeightJsonProperty extends JsonProperty<Modifier> {
        public WeightJsonProperty(Modifier value) {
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
                components.add(Component.translatable("tooltip.tacz.attachment.weight.increase").withStyle(ChatFormatting.RED));
            } else if (adsAddendTime < 0) {
                components.add(Component.translatable("tooltip.tacz.attachment.weight.decrease").withStyle(ChatFormatting.GREEN));
            }
        }
    }

    public static class Data {
        @Nullable
        @SerializedName("weight_modifier")
        private Modifier weightModifier;

        @SerializedName("weight")
        @Deprecated
        private float weightAddend = 0;

        @Nullable
        public Modifier getWeightModifier() {
            return weightModifier;
        }

        @Deprecated
        public float getWeightAddend() {
            return weightAddend;
        }
    }
}
