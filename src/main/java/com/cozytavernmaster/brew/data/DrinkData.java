package com.cozytavernmaster.brew.data;

import com.cozytavernmaster.CozyTavernMaster;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public record DrinkData(
        ResourceLocation drinkId,
        float alcoholPercentage,
        long ageTicks,
        int qualityStars,
        BarrelWoodType woodType,
        List<ResourceLocation> customEffects
) {
    public static final DrinkData DEFAULT_ALE = new DrinkData(
            CozyTavernMaster.id("hearth_amber_ale"),
            4.5f,
            24000L,
            3,
            BarrelWoodType.OAK,
            List.of(CozyTavernMaster.id("hearth_warmth"))
    );

    public DrinkData {
        qualityStars = Math.clamp(qualityStars, 1, 5);
        alcoholPercentage = Math.max(0.0f, alcoholPercentage);
        ageTicks = Math.max(0L, ageTicks);
        customEffects = List.copyOf(customEffects);
    }

    public static final Codec<DrinkData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ResourceLocation.CODEC.fieldOf("drink_id").forGetter(DrinkData::drinkId),
            Codec.FLOAT.fieldOf("alcohol_percentage").forGetter(DrinkData::alcoholPercentage),
            Codec.LONG.optionalFieldOf("age_ticks", 0L).forGetter(DrinkData::ageTicks),
            Codec.INT.optionalFieldOf("quality_stars", 1).forGetter(DrinkData::qualityStars),
            BarrelWoodType.CODEC.optionalFieldOf("wood_type", BarrelWoodType.OAK).forGetter(DrinkData::woodType),
            ResourceLocation.CODEC.listOf().optionalFieldOf("custom_effects", List.of()).forGetter(DrinkData::customEffects)
    ).apply(instance, DrinkData::new));

    public static final StreamCodec<ByteBuf, DrinkData> STREAM_CODEC = StreamCodec.of(
            (buf, data) -> {
                ResourceLocation.STREAM_CODEC.encode(buf, data.drinkId());
                ByteBufCodecs.FLOAT.encode(buf, data.alcoholPercentage());
                ByteBufCodecs.VAR_LONG.encode(buf, data.ageTicks());
                ByteBufCodecs.VAR_INT.encode(buf, data.qualityStars());
                BarrelWoodType.STREAM_CODEC.encode(buf, data.woodType());
                ByteBufCodecs.VAR_INT.encode(buf, data.customEffects().size());
                for (ResourceLocation effectId : data.customEffects()) {
                    ResourceLocation.STREAM_CODEC.encode(buf, effectId);
                }
            },
            buf -> {
                ResourceLocation drinkId = ResourceLocation.STREAM_CODEC.decode(buf);
                float alcohol = ByteBufCodecs.FLOAT.decode(buf);
                long ageTicks = ByteBufCodecs.VAR_LONG.decode(buf);
                int stars = ByteBufCodecs.VAR_INT.decode(buf);
                BarrelWoodType woodType = BarrelWoodType.STREAM_CODEC.decode(buf);
                int effectCount = ByteBufCodecs.VAR_INT.decode(buf);
                List<ResourceLocation> effects = new ArrayList<>(effectCount);
                for (int i = 0; i < effectCount; i++) {
                    effects.add(ResourceLocation.STREAM_CODEC.decode(buf));
                }
                return new DrinkData(drinkId, alcohol, ageTicks, stars, woodType, effects);
            }
    );
}
