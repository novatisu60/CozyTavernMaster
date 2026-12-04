package com.cozytavernmaster.registry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public record TavernPlayerStats(
        int packsOpened,
        Set<ResourceLocation> discoveredCards,
        int duelsWon,
        int duelsLost,
        Map<ResourceLocation, Integer> drinksBrewed,
        Optional<ResourceLocation> favoriteCard,
        int masteryXp
) {
    public static final TavernPlayerStats EMPTY = new TavernPlayerStats(
            0, Set.of(), 0, 0, Map.of(), Optional.empty(), 0
    );

    public TavernPlayerStats {
        packsOpened = Math.max(0, packsOpened);
        discoveredCards = Collections.unmodifiableSet(new LinkedHashSet<>(discoveredCards));
        duelsWon = Math.max(0, duelsWon);
        duelsLost = Math.max(0, duelsLost);
        drinksBrewed = Collections.unmodifiableMap(new HashMap<>(drinksBrewed));
        masteryXp = Math.max(0, masteryXp);
    }

    public static TavernPlayerStats empty() {
        return EMPTY;
    }

    public int getMasteryLevel() {
        return 1 + (masteryXp / 100);
    }

    public Optional<ResourceLocation> getMostBrewedDrink() {
        return drinksBrewed.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    public TavernPlayerStats withPackOpened() {
        return new TavernPlayerStats(
                packsOpened + 1, discoveredCards, duelsWon, duelsLost,
                drinksBrewed, favoriteCard, masteryXp + 5
        );
    }

    public TavernPlayerStats withDiscoveredCard(ResourceLocation cardId) {
        if (discoveredCards.contains(cardId)) {
            return this;
        }
        Set<ResourceLocation> next = new LinkedHashSet<>(discoveredCards);
        next.add(cardId);
        return new TavernPlayerStats(
                packsOpened, next, duelsWon, duelsLost,
                drinksBrewed, favoriteCard, masteryXp + 10
        );
    }

    public TavernPlayerStats withDuelResult(boolean won) {
        return new TavernPlayerStats(
                packsOpened, discoveredCards,
                won ? duelsWon + 1 : duelsWon,
                won ? duelsLost : duelsLost + 1,
                drinksBrewed, favoriteCard,
                masteryXp + (won ? 25 : 8)
        );
    }

    public TavernPlayerStats withDrinkBrewed(ResourceLocation drinkId) {
        Map<ResourceLocation, Integer> next = new HashMap<>(drinksBrewed);
        next.merge(drinkId, 1, Integer::sum);
        return new TavernPlayerStats(
                packsOpened, discoveredCards, duelsWon, duelsLost,
                next, favoriteCard, masteryXp + 12
        );
    }

    public TavernPlayerStats withFavoriteCard(ResourceLocation cardId) {
        return new TavernPlayerStats(
                packsOpened, discoveredCards, duelsWon, duelsLost,
                drinksBrewed, Optional.ofNullable(cardId), masteryXp
        );
    }

    public static final Codec<TavernPlayerStats> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.optionalFieldOf("packs_opened", 0).forGetter(TavernPlayerStats::packsOpened),
            ResourceLocation.CODEC.listOf()
                    .xmap(list -> (Set<ResourceLocation>) new LinkedHashSet<>(list), List::copyOf)
                    .optionalFieldOf("discovered_cards", Set.of())
                    .forGetter(TavernPlayerStats::discoveredCards),
            Codec.INT.optionalFieldOf("duels_won", 0).forGetter(TavernPlayerStats::duelsWon),
            Codec.INT.optionalFieldOf("duels_lost", 0).forGetter(TavernPlayerStats::duelsLost),
            Codec.unboundedMap(ResourceLocation.CODEC, Codec.INT)
                    .optionalFieldOf("drinks_brewed", Map.of())
                    .forGetter(TavernPlayerStats::drinksBrewed),
            ResourceLocation.CODEC.optionalFieldOf("favorite_card").forGetter(TavernPlayerStats::favoriteCard),
            Codec.INT.optionalFieldOf("mastery_xp", 0).forGetter(TavernPlayerStats::masteryXp)
    ).apply(instance, TavernPlayerStats::new));
}
