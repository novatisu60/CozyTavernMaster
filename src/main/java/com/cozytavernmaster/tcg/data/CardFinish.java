package com.cozytavernmaster.tcg.data;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;

import java.util.function.IntFunction;

public enum CardFinish implements StringRepresentable {
    NORMAL(0, "normal"),
    FOIL(1, "foil"),
    AGED(2, "aged");

    public static final Codec<CardFinish> CODEC = StringRepresentable.fromEnum(CardFinish::values);
    private static final IntFunction<CardFinish> BY_ID = ByIdMap.continuous(
            CardFinish::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO
    );
    public static final StreamCodec<ByteBuf, CardFinish> STREAM_CODEC =
            ByteBufCodecs.idMapper(BY_ID, CardFinish::getId);

    private final int id;
    private final String serializedName;

    CardFinish(int id, String serializedName) {
        this.id = id;
        this.serializedName = serializedName;
    }

    public int getId() {
        return id;
    }

    public String getTranslationKey() {
        return "finish.cozytavernmaster." + serializedName;
    }

    @Override
    public String getSerializedName() {
        return serializedName;
    }
}
