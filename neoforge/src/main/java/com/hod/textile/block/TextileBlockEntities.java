package com.hod.textile.block;

import com.hod.textile.HavahsTextile;
import com.hod.textile.block.entity.SpinningWheelBlockEntity;
import com.hod.textile.block.entity.TextileLoomBlockEntity;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TextileBlockEntities {

    public static final DeferredRegister<
        BlockEntityType<?>
    > BLOCK_ENTITY_TYPES = DeferredRegister.create(
        Registries.BLOCK_ENTITY_TYPE,
        HavahsTextile.MOD_ID
    );

    public static final Supplier<
        BlockEntityType<TextileLoomBlockEntity>
    > TEXTILE_LOOM = BLOCK_ENTITY_TYPES.register("textile_loom", () ->
        BlockEntityType.Builder.of(
            TextileLoomBlockEntity::new,
            TextileBlocks.TEXTILE_LOOM.get()
        ).build(null)
    );

    public static final Supplier<
        BlockEntityType<SpinningWheelBlockEntity>
    > SPINNING_WHEEL = BLOCK_ENTITY_TYPES.register("spinning_wheel", () ->
        BlockEntityType.Builder.of(
            SpinningWheelBlockEntity::new,
            TextileBlocks.SPINNING_WHEEL.get()
        ).build(null)
    );

    private TextileBlockEntities() {}
}
