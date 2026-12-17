package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api;

import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.SOURCE)
@Repeatable(Holder.class)
public @interface ValueModifiableAtRuntime {
    /**
     *
     */
    Class<?> value();
}


/**
 * @author ChloePrime
 * @since 1.1.7
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.SOURCE)
@interface Holder {
    ValueModifiableAtRuntime[] value();
}
