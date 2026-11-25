package com.hod.textile.serialization;

import com.hod.textile.common.color.TextileColor;
import com.hod.textile.common.design.TextileDesign;
import com.hod.textile.common.design.TextilePattern;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.netty.buffer.ByteBuf;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

import java.util.ArrayList;
import java.util.List;

public final class TextileCodecs {

    private TextileCodecs() {
    }

    // ------------------------------------------------------------
    // Textile Color
    // ------------------------------------------------------------

    public static final Codec<TextileColor> COLOR_CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    Codec.STRING.fieldOf("name")
                            .forGetter(TextileColor::name),

                    Codec.intRange(0, 0xFFFFFF).fieldOf("rgb")
                            .forGetter(TextileColor::rgb)
            ).apply(instance, TextileColor::new));

    public static final StreamCodec<ByteBuf, TextileColor> COLOR_STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.STRING_UTF8,
                    TextileColor::name,

                    ByteBufCodecs.VAR_INT,
                    TextileColor::rgb,

                    TextileColor::new
            );

    // ------------------------------------------------------------
    // Textile Pattern
    // ------------------------------------------------------------

    public static final Codec<TextilePattern> PATTERN_CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    Codec.STRING.fieldOf("pattern")
                            .forGetter(TextilePattern::patternId),

                    COLOR_CODEC.fieldOf("color")
                            .forGetter(TextilePattern::color)
            ).apply(instance, TextilePattern::new));

    public static final StreamCodec<ByteBuf, TextilePattern> PATTERN_STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.STRING_UTF8,
                    TextilePattern::patternId,

                    COLOR_STREAM_CODEC,
                    TextilePattern::color,

                    TextilePattern::new
            );

    // ------------------------------------------------------------
    // Textile Design
    // ------------------------------------------------------------

    public static final Codec<TextileDesign> DESIGN_CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    COLOR_CODEC.fieldOf("base_color")
                            .forGetter(TextileDesign::baseColor),

                    PATTERN_CODEC.listOf()
                            .fieldOf("patterns")
                            .forGetter(TextileDesign::patterns)
            ).apply(instance, TextileDesign::new));

    public static final StreamCodec<ByteBuf, TextileDesign> DESIGN_STREAM_CODEC =
            StreamCodec.of(
                    (buffer, design) -> {
                        COLOR_STREAM_CODEC.encode(buffer, design.baseColor());

                        ByteBufCodecs.VAR_INT.encode(
                                buffer,
                                design.patterns().size()
                        );

                        for (TextilePattern pattern : design.patterns()) {
                            PATTERN_STREAM_CODEC.encode(buffer, pattern);
                        }
                    },
                    buffer -> {
                        TextileColor baseColor =
                                COLOR_STREAM_CODEC.decode(buffer);

                        int count = ByteBufCodecs.VAR_INT.decode(buffer);

                        if (count < 0 ||
                                count > TextileDesign.DEFAULT_MAX_PATTERNS) {
                            throw new IllegalArgumentException(
                                    "Invalid textile pattern count: " + count
                            );
                        }

                        List<TextilePattern> patterns =
                                new ArrayList<>(count);

                        for (int i = 0; i < count; i++) {
                            patterns.add(
                                    PATTERN_STREAM_CODEC.decode(buffer)
                            );
                        }

                        return new TextileDesign(baseColor, patterns);
                    }
            );
}
