package com.hod.textile.client.render;

import com.hod.blockbench.common.geometry.ModelBounds;
import com.hod.blockbench.common.render.BlockbenchModelInstance;
import com.hod.blockbench.model.ModelVector3;
import com.hod.textile.block.SpinningWheelBlock;
import com.hod.textile.block.entity.SpinningWheelBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;

public final class SpinningWheelBlockEntityRenderer
    implements BlockEntityRenderer<SpinningWheelBlockEntity>
{

    private static final float BLOCKBENCH_UNITS_PER_BLOCK = 16.0F;

    public SpinningWheelBlockEntityRenderer(
        BlockEntityRendererProvider.Context context
    ) {}

    @Override
    public void render(
        SpinningWheelBlockEntity blockEntity,
        float partialTick,
        PoseStack poseStack,
        MultiBufferSource bufferSource,
        int packedLight,
        int packedOverlay
    ) {
        SpinningWheelRenderState renderState = SpinningWheelRenderManager.get(
            blockEntity
        );

        if (renderState == null) {
            return;
        }

        BlockbenchModelInstance model = renderState.model();

        ModelBounds bounds = model.geometry().bounds().orElse(null);

        if (bounds == null) {
            return;
        }

        ModelVector3 min = bounds.min();
        ModelVector3 center = bounds.center();

        Direction facing = blockEntity
            .getBlockState()
            .getValue(SpinningWheelBlock.FACING);

        float rotation = switch (facing) {
            case NORTH -> 0.0F;
            case EAST -> -90.0F;
            case SOUTH -> 180.0F;
            case WEST -> 90.0F;
            default -> 0.0F;
        };

        poseStack.pushPose();

        try {
            poseStack.translate(0.5, 0.0, 0.5);

            poseStack.mulPose(Axis.YP.rotationDegrees(rotation));

            poseStack.translate(
                -center.x() / BLOCKBENCH_UNITS_PER_BLOCK,
                -min.y() / BLOCKBENCH_UNITS_PER_BLOCK,
                -center.z() / BLOCKBENCH_UNITS_PER_BLOCK
            );

            model.render(poseStack, bufferSource, packedLight, packedOverlay);
        } finally {
            poseStack.popPose();
        }
    }
}
