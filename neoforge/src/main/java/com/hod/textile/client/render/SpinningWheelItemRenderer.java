package com.hod.textile.client.render;

import com.hod.blockbench.common.geometry.ModelBounds;
import com.hod.blockbench.common.render.BlockbenchModelInstance;
import com.hod.blockbench.model.ModelVector3;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public final class SpinningWheelItemRenderer
    extends BlockEntityWithoutLevelRenderer
{

    private static final float BLOCKBENCH_UNITS_PER_BLOCK = 16.0F;

    public SpinningWheelItemRenderer() {
        super(
            Minecraft.getInstance().getBlockEntityRenderDispatcher(),
            Minecraft.getInstance().getEntityModels()
        );
    }

    @Override
    public void renderByItem(
        ItemStack stack,
        ItemDisplayContext displayContext,
        PoseStack poseStack,
        MultiBufferSource bufferSource,
        int packedLight,
        int packedOverlay
    ) {
        BlockbenchModelInstance model =
            SpinningWheelRenderManager.getItemModel();

        if (model == null) {
            return;
        }

        ModelBounds bounds = model.geometry().bounds().orElse(null);

        if (bounds == null) {
            return;
        }

        ModelVector3 min = bounds.min();
        ModelVector3 center = bounds.center();

        poseStack.pushPose();

        try {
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
