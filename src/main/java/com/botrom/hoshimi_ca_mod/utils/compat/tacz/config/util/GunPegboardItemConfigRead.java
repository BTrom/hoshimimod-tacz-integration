package com.botrom.hoshimi_ca_mod.utils.compat.tacz.config.util;

import com.botrom.hoshimi_ca_mod.utils.Utils;
import com.google.common.collect.Lists;
import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IAmmo;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IAmmoBox;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IAttachment;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IGun;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.config.sync.SyncConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

public final class GunPegboardItemConfigRead {
    private static final List<ResourceLocation> WHITELIST = Lists.newArrayList();
    private static final List<ResourceLocation> BLACKLIST = Lists.newArrayList();
    private static final TagKey<Item> WHITELIST_ITEMS = ItemTags.create(Utils.createResourceLocation("gun_pegboard/whitelist"));
    private static final TagKey<Item> BLACKLIST_ITEMS = ItemTags.create(Utils.createResourceLocation("gun_pegboard/blacklist"));

    private GunPegboardItemConfigRead() {
    }

    public static void init() {
        WHITELIST.clear();
        BLACKLIST.clear();
        handleConfigData(SyncConfig.GUN_PEGBOARD_WHITELIST_ITEMS.get(), WHITELIST);
        handleConfigData(SyncConfig.GUN_PEGBOARD_BLACKLIST_ITEMS.get(), BLACKLIST);
    }

    public static boolean canPlace(ItemStack stack) {
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(stack.getItem());
        if (itemId == null) {
            return false;
        }
        if (BLACKLIST.contains(itemId) || stack.is(BLACKLIST_ITEMS)) {
            return false;
        }
        if (WHITELIST.contains(itemId) || stack.is(WHITELIST_ITEMS)) {
            return true;
        }
        Item item = stack.getItem();
        return item instanceof IGun || item instanceof IAttachment || item instanceof IAmmo || item instanceof IAmmoBox;
    }

    private static void handleConfigData(List<String> configData, List<ResourceLocation> storeList) {
        configData.forEach(data -> {
            if (StringUtils.isBlank(data)) {
                return;
            }
            storeList.add(new ResourceLocation(data));
        });
    }
}
