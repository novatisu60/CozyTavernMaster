package com.cozytavernmaster.tcg.data;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;

import java.util.function.IntFunction;

public enum CardArchetype implements StringRepresentable {
    ALE(0, "ale", 0xD98A2B),
    HEARTH(1, "hearth", 0xD94E3B),
    SHADOW(2, "shadow", 0x6D5A8C),
    WILD(3, "wild", 0x4E9A51),
    RELIC(4, "relic", 0x4EA8B8);

    public static final Codec<CardArchetype> CODEC = StringRepresentable.fromEnum(CardArchetype::values);
    private static final IntFunction<CardArchetype> BY_ID = ByIdMap.continuous(
            CardArchetype::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO
    );
    public static final StreamCodec<ByteBuf, CardArchetype> STREAM_CODEC =
            ByteBufCodecs.idMapper(BY_ID, CardArchetype::getId);

    private final int id;
    private final String serializedName;
    private final int accentColor;

    CardArchetype(int id, String serializedName, int accentColor) {
        this.id = id;
        this.serializedName = serializedName;
        this.accentColor = accentColor;
    }

    public int getId() {
        return id;
    }

    public int getAccentColor() {
        return accentColor;
    }

    public String getTranslationKey() {
        return "archetype.cozytavernmaster." + serializedName;
    }

    @Override
    public String getSerializedName() {
        return serializedName;
    }
}
