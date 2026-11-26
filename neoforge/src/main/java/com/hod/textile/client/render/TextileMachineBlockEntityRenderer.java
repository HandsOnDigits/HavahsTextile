package com.hod.textile.client.render;

import com.hod.blockbench.common.render.BlockbenchModelInstance;
import com.hod.blockbench.common.render.texture.ModelTextureManager;
import com.hod.blockbench.loader.BlockbenchModelLoader;
import com.hod.textile.HavahsTextile;
import com.hod.textile.block.TextileMachineBlock;
import com.hod.textile.block.entity.TextileMachineBlockEntity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;

import com.mojang.math.Axis;
import net.minecraft.server.packs.resources.Resource;

import org.slf4j.Logger;

import java.io.IOException;
import java.io.InputStream;

public final class TextileMachineBlockEntityRenderer
        implements BlockEntityRenderer<TextileMachineBlockEntity> {

    private static final Logger LOGGER = LogUtils.getLogger();

    private static final ResourceLocation MODEL_LOCATION =
            ResourceLocation.fromNamespaceAndPath(
                    HavahsTextile.MOD_ID,
                    "bbmodels/textile_machine.bbmodel"
            );

    private static final float FLOOR_OFFSET = 1.37602F / 16.0F;
    private static final float DEPTH_OFFSET = 0.33362F / 16.0F;

    private static BlockbenchModelInstance modelInstance;

    public TextileMachineBlockEntityRenderer(
            BlockEntityRendererProvider.Context context
    ) {
    }

    private static BlockbenchModelInstance getModel() {
        if (modelInstance != null) {
            return modelInstance;
        }

        Minecraft minecraft = Minecraft.getInstance();

        try {
            Resource resource = minecraft.getResourceManager()
                    .getResource(MODEL_LOCATION)
                    .orElseThrow(() -> new IOException(
                            "Missing model: " + MODEL_LOCATION
                    ));

            try (InputStream input = resource.open()) {
                var model = BlockbenchModelLoader.load(input);

                modelInstance = BlockbenchModelInstance.create(
                        model,
                        new ModelTextureManager(minecraft.getTextureManager()),
                        minecraft.getResourceManager()
                );
            }

            return modelInstance;
        } catch (IOException exception) {
            LOGGER.error("Failed to load Textile Machine model", exception);
            return null;
        }
    }

    @Override
    public void render(
            TextileMachineBlockEntity blockEntity,
            float partialTick,
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight,
            int packedOverlay
    ) {
        BlockbenchModelInstance model = getModel();

        if (model == null) {
            return;
        }

        BlockState state = blockEntity.getBlockState();
        Direction facing = state.getValue(TextileMachineBlock.FACING);

        float rotation = switch (facing) {
            case NORTH -> 0.0F;
            case EAST -> -90.0F;
            case SOUTH -> 180.0F;
            case WEST -> 90.0F;
            default -> 0.0F;
        };

        poseStack.pushPose();

        // Move the model origin to the center of the block.
        poseStack.translate(0.5, 0.0, 0.5);

        // Rotate around the block center.
        poseStack.mulPose(Axis.YP.rotationDegrees(rotation));

        // Align the model with the block floor and center.
        poseStack.translate(0.0, FLOOR_OFFSET, DEPTH_OFFSET);

        model.render(
                poseStack,
                bufferSource,
                packedLight,
                packedOverlay
        );

        poseStack.popPose();
    }
}