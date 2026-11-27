package com.hod.textile.block;

import com.hod.textile.HavahsTextile;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TextileBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
        DeferredRegister.createBlocks(HavahsTextile.MOD_ID);

    public static final DeferredRegister.Items ITEMS =
        DeferredRegister.createItems(HavahsTextile.MOD_ID);

    public static final DeferredBlock<TextileLoomBlock> TEXTILE_LOOM =
        BLOCKS.registerBlock(
            "textile_loom",
            TextileLoomBlock::new,
            BlockBehaviour.Properties.of().strength(3.5F).noOcclusion()
        );

    public static final DeferredBlock<SpinningWheelBlock> SPINNING_WHEEL =
        BLOCKS.registerBlock(
            "spinning_wheel",
            SpinningWheelBlock::new,
            BlockBehaviour.Properties.of().strength(2.5F).noOcclusion()
        );

    public static final DeferredItem<?> SPINNING_WHEEL_ITEM =
        ITEMS.registerSimpleBlockItem(SPINNING_WHEEL);

    public static final DeferredItem<?> TEXTILE_LOOM_ITEM =
        ITEMS.registerSimpleBlockItem(TEXTILE_LOOM);

    private TextileBlocks() {}
}
