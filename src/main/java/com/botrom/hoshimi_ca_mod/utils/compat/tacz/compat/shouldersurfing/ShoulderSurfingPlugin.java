package com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.shouldersurfing;

import com.github.exopandora.shouldersurfing.api.plugin.IShoulderSurfingPlugin;
import com.github.exopandora.shouldersurfing.api.plugin.IShoulderSurfingRegistrar;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IGun;

public class ShoulderSurfingPlugin implements IShoulderSurfingPlugin {
	@Override
	public void register(IShoulderSurfingRegistrar registrar) {
		registrar.registerAdaptiveItemCallback(itemStack -> itemStack.getItem() instanceof IGun);
	}
}
