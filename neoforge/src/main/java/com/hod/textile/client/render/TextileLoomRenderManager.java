package com.hod.textile.client.render;

import com.hod.blockbench.common.render.BlockbenchModelInstance;
import com.hod.blockbench.common.render.texture.ModelTextureManager;
import com.hod.blockbench.loader.BlockbenchModelLoader;
import com.hod.blockbench.model.BlockbenchModel;
import com.hod.textile.HavahsTextile;
import com.hod.textile.block.entity.TextileLoomBlockEntity;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import org.slf4j.Logger;

public final class TextileLoomRenderManager {

    private static final Logger LOGGER = LogUtils.getLogger();

    private static final ResourceLocation MODEL_LOCATION =
        ResourceLocation.fromNamespaceAndPath(
            HavahsTextile.MOD_ID,
            "bbmodels/textile_loom.bbmodel"
        );

    private static final Map<
        TextileLoomBlockEntity,
        TextileLoomRenderState
    > INSTANCES = new HashMap<>();

    private static BlockbenchModel loadedModel;

    private static BlockbenchModelInstance itemModelInstance;

    private TextileLoomRenderManager() {}

    public static TextileLoomRenderState get(
        TextileLoomBlockEntity blockEntity
    ) {
        TextileLoomRenderState existing = INSTANCES.get(blockEntity);

        if (existing != null) {
            return existing;
        }

        try {
            BlockbenchModelInstance modelInstance = createModelInstance();

            TextileLoomRenderState state = new TextileLoomRenderState(
                blockEntity,
                modelInstance
            );

            INSTANCES.put(blockEntity, state);

            return state;
        } catch (IOException | RuntimeException exception) {
            LOGGER.error(
                "Failed to create Textile Loom model instance",
                exception
            );

            return null;
        }
    }

    /**
     * Returns the shared, non-animated item model instance.
     */
    public static BlockbenchModelInstance getItemModel() {
        if (itemModelInstance != null && !itemModelInstance.isClosed()) {
            return itemModelInstance;
        }

        try {
            itemModelInstance = createModelInstance();
            return itemModelInstance;
        } catch (IOException | RuntimeException exception) {
            LOGGER.error(
                "Failed to create Textile Loom item model instance",
                exception
            );

            return null;
        }
    }

    private static BlockbenchModelInstance createModelInstance() throws IOException {
        Minecraft minecraft = Minecraft.getInstance();

        if (loadedModel == null) {
            Resource resource = minecraft
                .getResourceManager()
                .getResource(MODEL_LOCATION)
                .orElseThrow(() ->
                    new IOException("Missing model: " + MODEL_LOCATION)
                );

            try (InputStream input = resource.open()) {
                loadedModel = BlockbenchModelLoader.load(input);
            }
        }

        return BlockbenchModelInstance.create(
            loadedModel,
            new ModelTextureManager(minecraft.getTextureManager()),
            minecraft.getResourceManager(),
            false
        );
    }

    public static void tick() {
        Minecraft minecraft = Minecraft.getInstance();

        Iterator<
            Map.Entry<TextileLoomBlockEntity, TextileLoomRenderState>
        > iterator = INSTANCES.entrySet().iterator();

        while (iterator.hasNext()) {
            var entry = iterator.next();

            TextileLoomBlockEntity blockEntity = entry.getKey();

            boolean invalid =
                minecraft.level == null ||
                blockEntity.isRemoved() ||
                blockEntity.getLevel() != minecraft.level ||
                minecraft.level.getBlockEntity(blockEntity.getBlockPos()) !=
                    blockEntity;

            if (invalid) {
                entry.getValue().close();
                iterator.remove();
                continue;
            }

            entry.getValue().tick();
        }
    }

    /**
     * Releases every runtime instance.
     *
     * Called during resource reloads and when leaving a world.
     */
    public static void clear() {
        for (TextileLoomRenderState state : INSTANCES.values()) {
            state.close();
        }

        INSTANCES.clear();

        if (itemModelInstance != null) {
            itemModelInstance.close();
            itemModelInstance = null;
        }

        loadedModel = null;
    }
}
