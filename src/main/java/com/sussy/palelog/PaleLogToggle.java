package com.sussy.palelog;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;

public final class PaleLogToggle {
    public static boolean hidden = false;

    public static boolean shouldHide(Block block) {
        return hidden && block == Blocks.STRIPPED_PALE_OAK_LOG;
    }
}
