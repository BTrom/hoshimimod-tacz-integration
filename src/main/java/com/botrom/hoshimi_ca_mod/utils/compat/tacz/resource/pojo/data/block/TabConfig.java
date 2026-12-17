package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.block;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.registry.ModItems;
import com.botrom.hoshimi_ca_mod.utils.Utils;
import com.google.gson.*;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.DefaultAssets;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.builder.AmmoItemBuilder;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.builder.AttachmentItemBuilder;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.builder.GunItemBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.crafting.CraftingHelper;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import java.util.List;

public record TabConfig(ResourceLocation id, String name, ItemStack icon) {
    public static final ResourceLocation TAB_AMMO = Utils.createResourceLocation("ammo");

    public static final ResourceLocation TAB_PISTOL = Utils.createResourceLocation("pistol");
    public static final ResourceLocation TAB_SNIPER = Utils.createResourceLocation("sniper");
    public static final ResourceLocation TAB_DMR = Utils.createResourceLocation("dmr");
    public static final ResourceLocation TAB_RIFLE = Utils.createResourceLocation("rifle");
    public static final ResourceLocation TAB_SHOTGUN = Utils.createResourceLocation("shotgun");
    public static final ResourceLocation TAB_SMG = Utils.createResourceLocation("smg");
    public static final ResourceLocation TAB_RPG = Utils.createResourceLocation("rpg");
    public static final ResourceLocation TAB_MG = Utils.createResourceLocation("mg");

    public static final ResourceLocation TAB_SCOPE = Utils.createResourceLocation("scope");
    public static final ResourceLocation TAB_MUZZLE = Utils.createResourceLocation("muzzle");
    public static final ResourceLocation TAB_STOCK = Utils.createResourceLocation("stock");
    public static final ResourceLocation TAB_GRIP = Utils.createResourceLocation("grip");
    public static final ResourceLocation TAB_EXTENDED_MAG = Utils.createResourceLocation("extended_mag");
    public static final ResourceLocation TAB_LASER = Utils.createResourceLocation("laser");

    public static final ResourceLocation TAB_MISC = Utils.createResourceLocation("misc");
    public static final ResourceLocation TAB_EMPTY = Utils.createResourceLocation("empty");

    public static final List<TabConfig> DEFAULT_TABS = List.of(
            new TabConfig(TabConfig.TAB_AMMO, "tacz.type.ammo.name", AmmoItemBuilder.create().setId(DefaultAssets.DEFAULT_AMMO_ID).build()),
            new TabConfig(TabConfig.TAB_PISTOL, "tacz.type.pistol.name", GunItemBuilder.create().setId(Utils.createResourceLocation("glock_17")).forceBuild()),
            new TabConfig(TabConfig.TAB_SNIPER, "tacz.type.sniper.name", GunItemBuilder.create().setId(Utils.createResourceLocation("ai_awp")).forceBuild()),
            new TabConfig(TabConfig.TAB_DMR, "tacz.type.dmr.name", GunItemBuilder.create().setId(Utils.createResourceLocation("mk14")).forceBuild()),
            new TabConfig(TabConfig.TAB_RIFLE, "tacz.type.rifle.name", GunItemBuilder.create().setId(Utils.createResourceLocation("ak47")).forceBuild()),
            new TabConfig(TabConfig.TAB_SHOTGUN, "tacz.type.shotgun.name", GunItemBuilder.create().setId(Utils.createResourceLocation("db_short")).forceBuild()),
            new TabConfig(TabConfig.TAB_SMG, "tacz.type.smg.name", GunItemBuilder.create().setId(Utils.createResourceLocation("hk_mp5a5")).forceBuild()),
            new TabConfig(TabConfig.TAB_RPG, "tacz.type.rpg.name", GunItemBuilder.create().setId(Utils.createResourceLocation("rpg7")).forceBuild()),
            new TabConfig(TabConfig.TAB_MG, "tacz.type.mg.name", GunItemBuilder.create().setId(Utils.createResourceLocation("m249")).forceBuild()),
            new TabConfig(TabConfig.TAB_SCOPE, "tacz.type.scope.name",  AttachmentItemBuilder.create().setId(Utils.createResourceLocation("scope_acog_ta31")).build()),
            new TabConfig(TabConfig.TAB_MUZZLE, "tacz.type.muzzle.name", AttachmentItemBuilder.create().setId(Utils.createResourceLocation("muzzle_compensator_trident")).build()),
            new TabConfig(TabConfig.TAB_STOCK, "tacz.type.stock.name", AttachmentItemBuilder.create().setId(Utils.createResourceLocation("stock_militech_b5")).build()),
            new TabConfig(TabConfig.TAB_GRIP, "tacz.type.grip.name", AttachmentItemBuilder.create().setId(Utils.createResourceLocation("grip_magpul_afg_2")).build()),
            new TabConfig(TabConfig.TAB_EXTENDED_MAG, "tacz.type.extended_mag.name", AttachmentItemBuilder.create().setId(Utils.createResourceLocation("extended_mag_3")).build()),
            new TabConfig(TabConfig.TAB_LASER, "tacz.type.laser.name", AttachmentItemBuilder.create().setId(Utils.createResourceLocation("laser_compact")).build()),
            new TabConfig(TabConfig.TAB_MISC, "tacz.type.misc.name", ModItems.GUN_SMITH_TABLE.get().getDefaultInstance())
    );

    public static class Deserializer implements JsonDeserializer<TabConfig> {
        @Override
        public TabConfig deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            if (!json.isJsonObject()) {
                throw new JsonParseException("TabConfig must be a JSON object");
            }
            JsonObject object = json.getAsJsonObject();
            if (!object.has("id") || !object.get("id").isJsonPrimitive()) {
                throw new JsonParseException("TabConfig must have an id");
            }
            ResourceLocation id = context.deserialize(object.get("id"), ResourceLocation.class);
            JsonObject iconJson = GsonHelper.getAsJsonObject(object, "icon").deepCopy();
            if (iconJson.has("item") && iconJson.get("item").isJsonPrimitive()) {
                String itemStr = iconJson.get("item").getAsString();
                if (itemStr.startsWith("tacz:")) {
                    iconJson.addProperty("item", HoshimiCulinaryMod.MOD_ID + ":" + itemStr.substring(5));
                }
            }
            ItemStack icon = CraftingHelper.getItemStack(iconJson, true);
            String name = GsonHelper.getAsString(object, "name", "tacz.type.unknown.name");
            return new TabConfig(id, name, icon);
        }
    }

    @NotNull
    public Component getName() {
        return Component.translatable(name==null ? "tacz.type.unknown.name" : name);
    }
}
