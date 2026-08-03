package be.odleift.yonder.client.climate;


import net.minecraft.world.level.biome.Biomes;

import java.util.List;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;

public final class YonderBiomeRegistry {

    private YonderBiomeRegistry() {
    }

    public static final List<YonderBiomeProfile> BIOMES =
            List.of(

                    new YonderBiomeProfile(Biomes.WARM_OCEAN, 10, 0),
                    new YonderBiomeProfile(Biomes.DESERT, 0, 30),
                    new YonderBiomeProfile(Biomes.BADLANDS, 10, 30),
                    new YonderBiomeProfile(Biomes.ERODED_BADLANDS, 10, 30),
                    new YonderBiomeProfile(Biomes.WINDSWEPT_SAVANNA, 26, 72),
                    new YonderBiomeProfile(Biomes.WOODED_BADLANDS, 11, 40),
                    new YonderBiomeProfile(Biomes.LUKEWARM_OCEAN, 16, 0),
                    new YonderBiomeProfile(Biomes.DEEP_LUKEWARM_OCEAN, 18, 0),
                    new YonderBiomeProfile(Biomes.MANGROVE_SWAMP, 26, 36),
                    new YonderBiomeProfile(Biomes.SAVANNA, 22, 50),
                    new YonderBiomeProfile(Biomes.SAVANNA_PLATEAU, 28, 50),
                    new YonderBiomeProfile(Biomes.STONY_PEAKS, 30, 50),
                    new YonderBiomeProfile(Biomes.FOREST, 32, 65),
                    new YonderBiomeProfile(Biomes.PLAINS, 34, 65),
                    new YonderBiomeProfile(Biomes.BEACH, 36, 0),
                    new YonderBiomeProfile(Biomes.JUNGLE, 38, 50),
                    new YonderBiomeProfile(Biomes.SPARSE_JUNGLE, 40, 50),
                    new YonderBiomeProfile(Biomes.BAMBOO_JUNGLE, 28, 50),
                    new YonderBiomeProfile(Biomes.OCEAN, 42, 0),
                    new YonderBiomeProfile(Biomes.DEEP_OCEAN, 44, 0),
                    new YonderBiomeProfile(Biomes.CHERRY_GROVE, 46, 36),
                    new YonderBiomeProfile(Biomes.FLOWER_FOREST, 48, 36),
                    new YonderBiomeProfile(Biomes.FROZEN_PEAKS, 52, 74),
                    new YonderBiomeProfile(Biomes.JAGGED_PEAKS, 55, 74),
                    new YonderBiomeProfile(Biomes.MEADOW, 50, 49),
                    new YonderBiomeProfile(Biomes.SUNFLOWER_PLAINS, 50, 36),
                    new YonderBiomeProfile(Biomes.WINDSWEPT_HILLS, 63, 74),
                    new YonderBiomeProfile(Biomes.SNOWY_SLOPES, 53, 49),
                    new YonderBiomeProfile(Biomes.BIRCH_FOREST, 45, 36),
                    new YonderBiomeProfile(Biomes.GROVE, 63, 74),
                    new YonderBiomeProfile(Biomes.OLD_GROWTH_BIRCH_FOREST, 44, 36),
                    new YonderBiomeProfile(Biomes.WINDSWEPT_FOREST, 63, 74),
                    new YonderBiomeProfile(Biomes.DARK_FOREST, 46, 36),
                    new YonderBiomeProfile(Biomes.PALE_GARDEN, 44, 36),
                    new YonderBiomeProfile(Biomes.COLD_OCEAN, 60, 0),
                    new YonderBiomeProfile(Biomes.DEEP_COLD_OCEAN, 56, 0),
                    new YonderBiomeProfile(Biomes.RIVER, 2000, 0),
                    new YonderBiomeProfile(Biomes.SWAMP, 58, 33),
                    new YonderBiomeProfile(Biomes.WINDSWEPT_GRAVELLY_HILLS, 71, 58),
                    new YonderBiomeProfile(Biomes.TAIGA, 58, 50),
                    new YonderBiomeProfile(Biomes.OLD_GROWTH_PINE_TAIGA, 58, 50),
                    new YonderBiomeProfile(Biomes.OLD_GROWTH_SPRUCE_TAIGA, 58, 50),
                    new YonderBiomeProfile(Biomes.FROZEN_OCEAN, 80, 0),
                    new YonderBiomeProfile(Biomes.DEEP_FROZEN_OCEAN, 78, 0),
                    new YonderBiomeProfile(Biomes.FROZEN_RIVER, 2000, 0),
                    new YonderBiomeProfile(Biomes.ICE_SPIKES, 90, 45),
                    new YonderBiomeProfile(Biomes.SNOWY_BEACH, 84, 0),
                    new YonderBiomeProfile(Biomes.SNOWY_PLAINS, 82, 45),
                    new YonderBiomeProfile(Biomes.SNOWY_SLOPES, 78, 45),
                    new YonderBiomeProfile(Biomes.STONY_SHORE, 78, 45),
                    new YonderBiomeProfile(Biomes.MUSHROOM_FIELDS, 45, 60)

                    );

    public static List<YonderBiomeProfile> getCandidates(double latitude) {
        return BIOMES.stream()
                .filter(profile -> profile.matches(latitude))
                .toList();
    }

    public static YonderBiomeProfile getBest(double latitude) {
        YonderBiomeProfile best = null;
        double bestWeight = -1.0;
        for (YonderBiomeProfile profile : BIOMES) {
            double weight = profile.weight(latitude);
            if (weight > bestWeight) {
                bestWeight = weight;
                best = profile;
            }
        }
        return best;
    }
    public static YonderBiomeProfile getProfile(ResourceKey<Biome> biome) {

        for (YonderBiomeProfile profile : BIOMES) {
            if (profile.biome() == biome) {
                return profile;
            }
        }
        return null;
    }

}