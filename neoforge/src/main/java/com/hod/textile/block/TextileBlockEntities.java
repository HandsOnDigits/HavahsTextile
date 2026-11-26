package com.hod.textile.block;

import com.hod.textile.HavahsTextile;
import com.hod.textile.block.entity.TextileMachineBlockEntity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class TextileBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(
                    Registries.BLOCK_ENTITY_TYPE,
                    HavahsTextile.MOD_ID
            );

    public static final Supplier<BlockEntityType<TextileMachineBlockEntity>>
            TEXTILE_MACHINE = BLOCK_ENTITY_TYPES.register(
            "textile_machine",
            () -> BlockEntityType.Builder.of(
                    TextileMachineBlockEntity::new,
                    TextileBlocks.TEXTILE_MACHINE.get()
            ).build(null)
    );

    private TextileBlockEntities() {
    }
}