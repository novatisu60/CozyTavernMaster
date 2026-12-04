package com.cozytavernmaster.tcg.data;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;

import java.util.function.IntFunction;

public enum CardRarity implements StringRepresentable {
    COMMON(0, "common", 0xB8B2A6),
    UNCOMMON(1, "uncommon", 0x5EBF73),
    RARE(2, "rare", 0x4A90E2),
    EPIC(3, "epic", 0xA855F7),
    TAVERN_LEGEND(4, "tavern_legend", 0xF59E0B);

    public static final Codec<CardRarity> CODEC = StringRepresentable.fromEnum(CardRarity::values);
    private static final IntFunction<CardRarity> BY_ID = ByIdMap.continuous(
            CardRarity::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO
    );
    public static final StreamCodec<ByteBuf, CardRarity> STREAM_CODEC =
            ByteBufCodecs.idMapper(BY_ID, CardRarity::getId);

    private final int id;
    private final String serializedName;
    private final int rgbColor;

    CardRarity(int id, String serializedName, int rgbColor) {
        this.id = id;
        this.serializedName = serializedName;
        this.rgbColor = rgbColor;
    }

    public int getId() {
        return id;
    }

    public int getRgbColor() {
        return rgbColor;
    }

    public String getTranslationKey() {
        return "rarity.cozytavernmaster." + serializedName;
    }

    @Override
    public String getSerializedName() {
        return serializedName;
    }
}
