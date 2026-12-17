package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.model.papi;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.display.gun.RangefinderManager;
import net.minecraft.world.item.ItemStack;

import java.util.function.Function;

public class RangefinderPapi implements Function<ItemStack, String> {
    public static final String NAME = "rangefinder";

    @Override
    public String apply(ItemStack stack) {
        return RangefinderManager.getText(stack);
    }
}
