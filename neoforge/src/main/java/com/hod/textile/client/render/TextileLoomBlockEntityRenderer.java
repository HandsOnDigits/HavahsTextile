package com.hod.textile.client.render;

import com.hod.blockbench.common.render.BlockbenchModelInstance;
import com.hod.textile.block.TextileLoomBlock;
import com.hod.textile.block.entity.TextileLoomBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

public final class TextileLoomBlockEntityRenderer
    implements BlockEntityRenderer<TextileLoomBlockEntity>
{

    private static final float FLOOR_OFFSET = 1.37602F / 16.0F;
    private static final float DEPTH_OFFSET = 0.33362F / 16.0F;

    public TextileLoomBlockEntityRenderer(
        BlockEntityRendererProvider.Context context
    ) {}

    @Override
    public void render(
        TextileLoomBlockEntity blockEntity,
        float partialTick,
        PoseStack poseStack,
        MultiBufferSource bufferSource,
        int packedLight,
        int packedOverlay
    ) {
        TextileLoomRenderState renderState = TextileLoomRenderManager.get(
            blockEntity
        );

        if (renderState == null) {
            return;
        }

        BlockbenchModelInstance model = renderState.model();

        BlockState state = blockEntity.getBlockState();
        Direction facing = state.getValue(TextileLoomBlock.FACING);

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
            poseStack.translate(0.0, FLOOR_OFFSET, DEPTH_OFFSET);

            model.render(poseStack, bufferSource, packedLight, packedOverlay);
        } finally {
            poseStack.popPose();
        }
    }
}
