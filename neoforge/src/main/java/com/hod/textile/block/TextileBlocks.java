package com.hod.textile.block;

import com.hod.textile.HavahsTextile;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

public final class TextileBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(HavahsTextile.MOD_ID);

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(HavahsTextile.MOD_ID);

    public static final DeferredBlock<TextileMachineBlock> TEXTILE_MACHINE =
            BLOCKS.registerBlock(
                    "textile_machine",
                    TextileMachineBlock::new,
                    BlockBehaviour.Properties.of()
                            .strength(3.5F)
                            .noOcclusion()
            );

    public static final DeferredItem<?> TEXTILE_MACHINE_ITEM =
            ITEMS.registerSimpleBlockItem(TEXTILE_MACHINE);

    private TextileBlocks() {
    }
}