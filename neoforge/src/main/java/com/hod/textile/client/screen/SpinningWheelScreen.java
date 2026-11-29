package com.hod.textile.client.screen;

import com.hod.textile.block.entity.SpinningWheelBlockEntity;
import com.hod.textile.menu.SpinningWheelMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public final class SpinningWheelScreen
    extends AbstractContainerScreen<SpinningWheelMenu>
{

    private static final ResourceLocation INVENTORY_TEXTURE =
        ResourceLocation.fromNamespaceAndPath(
            "minecraft",
            "textures/gui/container/crafting_table.png"
        );

    private Button toggleButton;

    public SpinningWheelScreen(
        SpinningWheelMenu menu,
        Inventory playerInventory,
        Component title
    ) {
        super(menu, playerInventory, title);

        imageWidth = 176;
        imageHeight = 166;
    }

    @Override
    protected void init() {
        super.init();

        toggleButton = addRenderableWidget(
            Button.builder(Component.literal("Pause"), button -> {
                if (minecraft != null && minecraft.gameMode != null) {
                    minecraft.gameMode.handleInventoryButtonClick(
                        menu.containerId,
                        0
                    );
                }
            })
                .bounds(leftPos + 52, topPos + 56, 48, 16)
                .build()
        );
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        if (toggleButton != null) {
            toggleButton.setMessage(
                menu.isWorking()
                    ? Component.literal("Pause")
                    : Component.literal("Resume")
            );
        }

        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(
        GuiGraphics graphics,
        float partialTick,
        int mouseX,
        int mouseY
    ) {
        int x = leftPos;
        int y = topPos;

        // Draw the complete crafting table GUI background.
        graphics.blit(INVENTORY_TEXTURE, x, y, 0, 0, 176, 166, 256, 256);

        // Lighter machine background, keeping the decorative border visible.
        graphics.fill(x + 5, y + 5, x + 171, y + 78, 0xFF777777);

        // Custom machine slots.
        drawSlot(graphics, x + 56, y + 35);
        drawSlot(graphics, x + 116, y + 35);

        // Processing progress.
        int progressWidth = Math.max(
            0,
            Math.min(
                (menu.getProgress() * 34) /
                    SpinningWheelBlockEntity.MAX_PROGRESS,
                34
            )
        );

        // Visible progress-bar background.
        graphics.fill(x + 78, y + 38, x + 112, y + 46, 0xFF292929);

        // Progress fill.
        if (progressWidth > 0) {
            graphics.fill(
                x + 79,
                y + 39,
                x + 79 + progressWidth,
                y + 45,
                0xFFB88A42
            );
        }
    }

    private void drawSlot(GuiGraphics graphics, int x, int y) {
        graphics.fill(x, y, x + 18, y + 18, 0xFF171717);
        graphics.fill(x + 1, y + 1, x + 17, y + 17, 0xFF8B8B8B);
        graphics.fill(x + 2, y + 2, x + 16, y + 16, 0xFF454545);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, 8, 9, 0xFFE0E0E0);

        graphics.drawString(
            font,
            Component.literal("Wool"),
            56,
            24,
            0xFFE0E0E0
        );

        graphics.drawString(
            font,
            Component.literal("Thread"),
            116,
            24,
            0xFFE0E0E0
        );
    }
}
