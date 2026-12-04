package com.cozytavernmaster.tcg.data;

import com.cozytavernmaster.CozyTavernMaster;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;

public record CardData(
        ResourceLocation cardId,
        CardRarity rarity,
        CardFinish finish,
        CardArchetype archetype,
        int attack,
        int defense,
        int cost,
        String abilityId,
        String flavorText
) {
    public static final CardData DEFAULT = new CardData(
            CozyTavernMaster.id("hearth_barkeep"),
            CardRarity.COMMON,
            CardFinish.NORMAL,
            CardArchetype.HEARTH,
            2,
            3,
            2,
            "cozy_pour",
            "Always keeps a warm mug ready for weary travelers."
    );

    public static final Codec<CardData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ResourceLocation.CODEC.fieldOf("card_id").forGetter(CardData::cardId),
            CardRarity.CODEC.fieldOf("rarity").forGetter(CardData::rarity),
            CardFinish.CODEC.optionalFieldOf("finish", CardFinish.NORMAL).forGetter(CardData::finish),
            CardArchetype.CODEC.fieldOf("archetype").forGetter(CardData::archetype),
            Codec.INT.fieldOf("attack").forGetter(CardData::attack),
            Codec.INT.fieldOf("defense").forGetter(CardData::defense),
            Codec.INT.fieldOf("cost").forGetter(CardData::cost),
            Codec.STRING.optionalFieldOf("ability_id", "").forGetter(CardData::abilityId),
            Codec.STRING.optionalFieldOf("flavor_text", "").forGetter(CardData::flavorText)
    ).apply(instance, CardData::new));

    public static final StreamCodec<ByteBuf, CardData> STREAM_CODEC = StreamCodec.of(
            (buf, data) -> {
                ResourceLocation.STREAM_CODEC.encode(buf, data.cardId());
                CardRarity.STREAM_CODEC.encode(buf, data.rarity());
                CardFinish.STREAM_CODEC.encode(buf, data.finish());
                CardArchetype.STREAM_CODEC.encode(buf, data.archetype());
                ByteBufCodecs.VAR_INT.encode(buf, data.attack());
                ByteBufCodecs.VAR_INT.encode(buf, data.defense());
                ByteBufCodecs.VAR_INT.encode(buf, data.cost());
                ByteBufCodecs.STRING_UTF8.encode(buf, data.abilityId());
                ByteBufCodecs.STRING_UTF8.encode(buf, data.flavorText());
            },
            buf -> new CardData(
                    ResourceLocation.STREAM_CODEC.decode(buf),
                    CardRarity.STREAM_CODEC.decode(buf),
                    CardFinish.STREAM_CODEC.decode(buf),
                    CardArchetype.STREAM_CODEC.decode(buf),
                    ByteBufCodecs.VAR_INT.decode(buf),
                    ByteBufCodecs.VAR_INT.decode(buf),
                    ByteBufCodecs.VAR_INT.decode(buf),
                    ByteBufCodecs.STRING_UTF8.decode(buf),
                    ByteBufCodecs.STRING_UTF8.decode(buf)
            )
    );
}
