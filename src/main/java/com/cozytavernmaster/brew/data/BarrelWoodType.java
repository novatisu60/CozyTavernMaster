package com.cozytavernmaster.brew.data;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;

import java.util.function.IntFunction;

public enum BarrelWoodType implements StringRepresentable {
    OAK(0, "oak", 1.0f),
    SPRUCE(1, "spruce", 1.1f),
    DARK_OAK(2, "dark_oak", 1.2f),
    CHERRY(3, "cherry", 1.15f);

    public static final Codec<BarrelWoodType> CODEC = StringRepresentable.fromEnum(BarrelWoodType::values);
    private static final IntFunction<BarrelWoodType> BY_ID = ByIdMap.continuous(
            BarrelWoodType::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO
    );
    public static final StreamCodec<ByteBuf, BarrelWoodType> STREAM_CODEC =
            ByteBufCodecs.idMapper(BY_ID, BarrelWoodType::getId);

    private final int id;
    private final String serializedName;
    private final float agingQualityMultiplier;

    BarrelWoodType(int id, String serializedName, float agingQualityMultiplier) {
        this.id = id;
        this.serializedName = serializedName;
        this.agingQualityMultiplier = agingQualityMultiplier;
    }

    public int getId() {
        return id;
    }

    public float getAgingQualityMultiplier() {
        return agingQualityMultiplier;
    }

    @Override
    public String getSerializedName() {
        return serializedName;
    }
}
