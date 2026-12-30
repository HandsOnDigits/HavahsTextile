package com.hod.textile.item;

import com.hod.textile.common.color.TextileColor;
import com.hod.textile.common.color.TextileColors;
import java.util.Map;
import java.util.Optional;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class TextileThreadColors {

    private static final Map<Item, TextileColor> COLORS = Map.ofEntries(
        Map.entry(TextileItems.WHITE_THREAD.get(), TextileColors.WHITE),
        Map.entry(TextileItems.ORANGE_THREAD.get(), TextileColors.ORANGE),
        Map.entry(TextileItems.MAGENTA_THREAD.get(), TextileColors.MAGENTA),
        Map.entry(
            TextileItems.LIGHT_BLUE_THREAD.get(),
            TextileColors.LIGHT_BLUE
        ),
        Map.entry(TextileItems.YELLOW_THREAD.get(), TextileColors.YELLOW),
        Map.entry(TextileItems.LIME_THREAD.get(), TextileColors.LIME),
        Map.entry(TextileItems.PINK_THREAD.get(), TextileColors.PINK),
        Map.entry(TextileItems.GRAY_THREAD.get(), TextileColors.GRAY),
        Map.entry(
            TextileItems.LIGHT_GRAY_THREAD.get(),
            TextileColors.LIGHT_GRAY
        ),
        Map.entry(TextileItems.CYAN_THREAD.get(), TextileColors.CYAN),
        Map.entry(TextileItems.PURPLE_THREAD.get(), TextileColors.PURPLE),
        Map.entry(TextileItems.BLUE_THREAD.get(), TextileColors.BLUE),
        Map.entry(TextileItems.BROWN_THREAD.get(), TextileColors.BROWN),
        Map.entry(TextileItems.GREEN_THREAD.get(), TextileColors.GREEN),
        Map.entry(TextileItems.RED_THREAD.get(), TextileColors.RED),
        Map.entry(TextileItems.BLACK_THREAD.get(), TextileColors.BLACK)
    );

    private static final Map<Item, Item> SEWING_THREADS = Map.ofEntries(
        Map.entry(
            TextileItems.WHITE_THREAD.get(),
            TextileItems.WHITE_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.ORANGE_THREAD.get(),
            TextileItems.ORANGE_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.MAGENTA_THREAD.get(),
            TextileItems.MAGENTA_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.LIGHT_BLUE_THREAD.get(),
            TextileItems.LIGHT_BLUE_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.YELLOW_THREAD.get(),
            TextileItems.YELLOW_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.LIME_THREAD.get(),
            TextileItems.LIME_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.PINK_THREAD.get(),
            TextileItems.PINK_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.GRAY_THREAD.get(),
            TextileItems.GRAY_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.LIGHT_GRAY_THREAD.get(),
            TextileItems.LIGHT_GRAY_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.CYAN_THREAD.get(),
            TextileItems.CYAN_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.PURPLE_THREAD.get(),
            TextileItems.PURPLE_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.BLUE_THREAD.get(),
            TextileItems.BLUE_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.BROWN_THREAD.get(),
            TextileItems.BROWN_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.GREEN_THREAD.get(),
            TextileItems.GREEN_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.RED_THREAD.get(),
            TextileItems.RED_SEWING_THREAD.get()
        ),
        Map.entry(
            TextileItems.BLACK_THREAD.get(),
            TextileItems.BLACK_SEWING_THREAD.get()
        )
    );

    private static final Map<Item, TextileColor> SEWING_THREAD_COLORS =
        Map.ofEntries(
            Map.entry(
                TextileItems.WHITE_SEWING_THREAD.get(),
                TextileColors.WHITE
            ),
            Map.entry(
                TextileItems.ORANGE_SEWING_THREAD.get(),
                TextileColors.ORANGE
            ),
            Map.entry(
                TextileItems.MAGENTA_SEWING_THREAD.get(),
                TextileColors.MAGENTA
            ),
            Map.entry(
                TextileItems.LIGHT_BLUE_SEWING_THREAD.get(),
                TextileColors.LIGHT_BLUE
            ),
            Map.entry(
                TextileItems.YELLOW_SEWING_THREAD.get(),
                TextileColors.YELLOW
            ),
            Map.entry(
                TextileItems.LIME_SEWING_THREAD.get(),
                TextileColors.LIME
            ),
            Map.entry(
                TextileItems.PINK_SEWING_THREAD.get(),
                TextileColors.PINK
            ),
            Map.entry(
                TextileItems.GRAY_SEWING_THREAD.get(),
                TextileColors.GRAY
            ),
            Map.entry(
                TextileItems.LIGHT_GRAY_SEWING_THREAD.get(),
                TextileColors.LIGHT_GRAY
            ),
            Map.entry(
                TextileItems.CYAN_SEWING_THREAD.get(),
                TextileColors.CYAN
            ),
            Map.entry(
                TextileItems.PURPLE_SEWING_THREAD.get(),
                TextileColors.PURPLE
            ),
            Map.entry(
                TextileItems.BLUE_SEWING_THREAD.get(),
                TextileColors.BLUE
            ),
            Map.entry(
                TextileItems.BROWN_SEWING_THREAD.get(),
                TextileColors.BROWN
            ),
            Map.entry(
                TextileItems.GREEN_SEWING_THREAD.get(),
                TextileColors.GREEN
            ),
            Map.entry(TextileItems.RED_SEWING_THREAD.get(), TextileColors.RED),
            Map.entry(
                TextileItems.BLACK_SEWING_THREAD.get(),
                TextileColors.BLACK
            )
        );

    private static final Map<Item, Item> FABRICS = Map.ofEntries(
        Map.entry(
            TextileItems.WHITE_THREAD.get(),
            TextileItems.WHITE_FABRIC.get()
        ),
        Map.entry(
            TextileItems.ORANGE_THREAD.get(),
            TextileItems.ORANGE_FABRIC.get()
        ),
        Map.entry(
            TextileItems.MAGENTA_THREAD.get(),
            TextileItems.MAGENTA_FABRIC.get()
        ),
        Map.entry(
            TextileItems.LIGHT_BLUE_THREAD.get(),
            TextileItems.LIGHT_BLUE_FABRIC.get()
        ),
        Map.entry(
            TextileItems.YELLOW_THREAD.get(),
            TextileItems.YELLOW_FABRIC.get()
        ),
        Map.entry(
            TextileItems.LIME_THREAD.get(),
            TextileItems.LIME_FABRIC.get()
        ),
        Map.entry(
            TextileItems.PINK_THREAD.get(),
            TextileItems.PINK_FABRIC.get()
        ),
        Map.entry(
            TextileItems.GRAY_THREAD.get(),
            TextileItems.GRAY_FABRIC.get()
        ),
        Map.entry(
            TextileItems.LIGHT_GRAY_THREAD.get(),
            TextileItems.LIGHT_GRAY_FABRIC.get()
        ),
        Map.entry(
            TextileItems.CYAN_THREAD.get(),
            TextileItems.CYAN_FABRIC.get()
        ),
        Map.entry(
            TextileItems.PURPLE_THREAD.get(),
            TextileItems.PURPLE_FABRIC.get()
        ),
        Map.entry(
            TextileItems.BLUE_THREAD.get(),
            TextileItems.BLUE_FABRIC.get()
        ),
        Map.entry(
            TextileItems.BROWN_THREAD.get(),
            TextileItems.BROWN_FABRIC.get()
        ),
        Map.entry(
            TextileItems.GREEN_THREAD.get(),
            TextileItems.GREEN_FABRIC.get()
        ),
        Map.entry(TextileItems.RED_THREAD.get(), TextileItems.RED_FABRIC.get()),
        Map.entry(
            TextileItems.BLACK_THREAD.get(),
            TextileItems.BLACK_FABRIC.get()
        )
    );

    private TextileThreadColors() {}

    public static Optional<TextileColor> getColor(ItemStack stack) {
        return Optional.ofNullable(COLORS.get(stack.getItem()));
    }

    public static Optional<Item> getSewingThread(ItemStack threadStack) {
        return Optional.ofNullable(SEWING_THREADS.get(threadStack.getItem()));
    }

    public static Optional<TextileColor> getSewingThreadColor(ItemStack stack) {
        return Optional.ofNullable(SEWING_THREAD_COLORS.get(stack.getItem()));
    }

    public static Optional<Item> getFabric(ItemStack threadStack) {
        return Optional.ofNullable(FABRICS.get(threadStack.getItem()));
    }

    public static Optional<TextileColor> getFabricColor(ItemStack stack) {
        for (Map.Entry<Item, Item> entry : FABRICS.entrySet()) {
            if (entry.getValue() == stack.getItem()) {
                return Optional.ofNullable(COLORS.get(entry.getKey()));
            }
        }

        return Optional.empty();
    }
}
