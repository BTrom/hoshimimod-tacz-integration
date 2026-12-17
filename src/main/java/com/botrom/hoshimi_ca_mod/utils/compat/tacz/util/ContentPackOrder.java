package com.botrom.hoshimi_ca_mod.utils.compat.tacz.util;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import net.minecraft.resources.ResourceLocation;

import java.util.Comparator;
import java.util.Map;

public final class ContentPackOrder {
    public static final Comparator<String> NAMESPACE_ORDER = Comparator
            .comparingInt((String namespace) -> HoshimiCulinaryMod.MOD_ID.equals(namespace) ? 0 : 1)
            .thenComparing(Comparator.naturalOrder());

    private ContentPackOrder() {
    }

    public static <T> Comparator<Map.Entry<ResourceLocation, T>> byNamespace() {
        return Comparator.comparing(entry -> entry.getKey().getNamespace(), NAMESPACE_ORDER);
    }
}
