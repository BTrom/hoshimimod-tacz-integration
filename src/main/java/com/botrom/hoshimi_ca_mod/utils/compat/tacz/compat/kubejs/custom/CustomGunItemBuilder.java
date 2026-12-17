package com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.kubejs.custom;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.kubejs.TimelessKubeJSPlugin;
import dev.latvian.mods.kubejs.item.ItemBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class CustomGunItemBuilder extends ItemBuilder {
    public String typeName;

    public CustomGunItemBuilder(ResourceLocation i) {
        super(i);
        this.typeName = "kubejs_default";
    }

    public void setTypeName(String name) {
        this.typeName = name;
    }

    @Override
    public Item createObject() {
        TimelessKubeJSPlugin.registerGunType(typeName, RegistryObject.create(this.id, ForgeRegistries.ITEMS));
        return new KubeJSCustomGunItem();
    }
}
