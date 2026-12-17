package com.botrom.hoshimi_ca_mod.utils.compat.tacz.item;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.utils.Utils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class DefaultTableItem extends GunSmithTableItem{
    public static final ResourceLocation ID = Utils.createResourceLocation("gun_smith_table");
    public DefaultTableItem(Block block) {
        super(block);
    }

    @Override
    @NotNull
    public ResourceLocation getBlockId(ItemStack block) {
        return ID;
    }

    @Override
    public void setBlockId(ItemStack block, @Nullable ResourceLocation blockId) {
        // 默认块的id无效，锁定为"tacz:gun_smith_table"
    }
}
