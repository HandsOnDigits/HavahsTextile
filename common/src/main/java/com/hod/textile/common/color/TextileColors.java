package com.hod.textile.common.color;

import java.util.List;

public final class TextileColors {

    public static final TextileColor WHITE = new TextileColor(
        "white",
        0xF9FFFE
    );
    public static final TextileColor ORANGE = new TextileColor(
        "orange",
        0xF9801D
    );
    public static final TextileColor MAGENTA = new TextileColor(
        "magenta",
        0xC74EBD
    );
    public static final TextileColor LIGHT_BLUE = new TextileColor(
        "light_blue",
        0x3AB3DA
    );
    public static final TextileColor YELLOW = new TextileColor(
        "yellow",
        0xFED83D
    );
    public static final TextileColor LIME = new TextileColor("lime", 0x80C71F);
    public static final TextileColor PINK = new TextileColor("pink", 0xF38BAA);
    public static final TextileColor GRAY = new TextileColor("gray", 0x474F52);
    public static final TextileColor LIGHT_GRAY = new TextileColor(
        "light_gray",
        0x9D9D97
    );
    public static final TextileColor CYAN = new TextileColor("cyan", 0x169C9C);
    public static final TextileColor PURPLE = new TextileColor(
        "purple",
        0x8932B8
    );
    public static final TextileColor BLUE = new TextileColor("blue", 0x3C44AA);
    public static final TextileColor BROWN = new TextileColor(
        "brown",
        0x835432
    );
    public static final TextileColor GREEN = new TextileColor(
        "green",
        0x5E7C16
    );
    public static final TextileColor RED = new TextileColor("red", 0xB02E26);
    public static final TextileColor BLACK = new TextileColor(
        "black",
        0x1D1D21
    );

    public static final List<TextileColor> VANILLA = List.of(
        WHITE,
        ORANGE,
        MAGENTA,
        LIGHT_BLUE,
        YELLOW,
        LIME,
        PINK,
        GRAY,
        LIGHT_GRAY,
        CYAN,
        PURPLE,
        BLUE,
        BROWN,
        GREEN,
        RED,
        BLACK
    );

    public static int toArgb(TextileColor color) {
        return 0xFF000000 | color.rgb();
    }

    private TextileColors() {}
}
