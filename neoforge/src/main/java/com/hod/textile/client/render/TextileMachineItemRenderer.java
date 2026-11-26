package com.hod.textile.client.render;

import com.hod.blockbench.common.render.BlockbenchModelInstance;
import com.hod.blockbench.common.render.texture.ModelTextureManager;
import com.hod.blockbench.loader.BlockbenchModelLoader;
import com.hod.textile.HavahsTextile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;

public final class TextileMachineItemRenderer
    extends BlockEntityWithoutLevelRenderer
{

    private static final Logger LOGGER = LogUtils.getLogger();

    private static final ResourceLocation MODEL_LOCATION =
        ResourceLocation.fromNamespaceAndPath(
            HavahsTextile.MOD_ID,
            "bbmodels/textile_machine.bbmodel"
        );

    private BlockbenchModelInstance modelInstance;

    public TextileMachineItemRenderer() {
        super(
            Minecraft.getInstance().getBlockEntityRenderDispatcher(),
            Minecraft.getInstance().getEntityModels()
        );
    }

    private BlockbenchModelInstance getModel() {
        if (modelInstance != null) {
            return modelInstance;
        }

        Minecraft minecraft = Minecraft.getInstance();

        try {
            Resource resource = minecraft
                .getResourceManager()
                .getResource(MODEL_LOCATION)
                .orElseThrow(() ->
                    new IOException("Missing model: " + MODEL_LOCATION)
                );

            try (InputStream input = resource.open()) {
                var model = BlockbenchModelLoader.load(input);

                modelInstance = BlockbenchModelInstance.create(
                    model,
                    new ModelTextureManager(minecraft.getTextureManager()),
                    minecraft.getResourceManager(),
                    false
                );
            }

            return modelInstance;
        } catch (IOException exception) {
            LOGGER.error(
                "Failed to load Textile Machine item model",
                exception
            );
            return null;
        }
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
        BlockbenchModelInstance model = getModel();

        if (model == null) {
            return;
        }

        poseStack.pushPose();

        model.render(poseStack, bufferSource, packedLight, packedOverlay);

        poseStack.popPose();
    }
}
