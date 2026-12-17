package com.botrom.hoshimi_ca_mod.utils.compat.tacz.init;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.inventory.AmmoStorageMenu;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.inventory.GunSmithTableMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModContainer {
    public static final DeferredRegister<MenuType<?>> CONTAINER_TYPE = DeferredRegister.create(ForgeRegistries.MENU_TYPES, HoshimiCulinaryMod.MOD_ID);

    public static final RegistryObject<MenuType<GunSmithTableMenu>> GUN_SMITH_TABLE_MENU = CONTAINER_TYPE.register("gun_smith_table_menu", () -> GunSmithTableMenu.TYPE);
    public static final RegistryObject<MenuType<AmmoStorageMenu>> AMMO_STORAGE_MENU = CONTAINER_TYPE.register("ammo_storage_menu",
            () -> IForgeMenuType.create((windowId, inv, data) -> new AmmoStorageMenu(windowId, inv)));
}
