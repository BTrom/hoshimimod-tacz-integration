package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 *
 * 
 * @see com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.AttachmentPropertyManager#postChangeEvent(LivingEntity, ItemStack)
 * @author ChloePrime
 * @since 1.1.7
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.SOURCE)
public @interface CacheModifiableByScript {
}
