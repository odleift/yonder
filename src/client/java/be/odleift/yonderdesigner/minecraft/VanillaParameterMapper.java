package be.odleift.yonderdesigner.minecraft;

import com.mojang.datafixers.util.Pair;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class VanillaParameterMapper {

    private VanillaParameterMapper() {
    }

    public static List<VanillaBiomeParameters> map(
            List<Pair<Climate.ParameterPoint, ?>> values
    ) {

        Map<String, List<ClimateParameterPoint>> grouped =
                new LinkedHashMap<>();

        for (Pair<Climate.ParameterPoint, ?> pair : values) {

            if (!(pair.getSecond() instanceof Holder<?> holder)) {continue;}

            if (!(holder.value() instanceof Biome)) {continue;}

            @SuppressWarnings("unchecked")
            Holder<Biome> biomeHolder =
                    (Holder<Biome>) holder;

            ResourceKey<Biome> biomeKey =
                    biomeHolder
                            .unwrapKey()
                            .orElse(null);

            if (biomeKey == null) {
                continue;
            }

            Climate.ParameterPoint point =
                    pair.getFirst();

            ClimateParameterPoint mapped =
                    new ClimateParameterPoint(

                            Climate.unquantizeCoord(point.temperature().min()),
                            Climate.unquantizeCoord(point.temperature().max()),

                            Climate.unquantizeCoord(point.humidity().min()),
                            Climate.unquantizeCoord(point.humidity().max()),

                            Climate.unquantizeCoord(point.continentalness().min()),
                            Climate.unquantizeCoord(point.continentalness().max()),

                            Climate.unquantizeCoord(point.erosion().min()),
                            Climate.unquantizeCoord(point.erosion().max()),

                            Climate.unquantizeCoord(point.depth().min()),
                            Climate.unquantizeCoord(point.depth().max()),

                            Climate.unquantizeCoord(point.weirdness().min()),
                            Climate.unquantizeCoord(point.weirdness().max()),

                            (int) point.offset(),

                            biomeKey.identifier().toString()

                    );

            grouped
                    .computeIfAbsent(
                            biomeKey.identifier().toString(),
                            k -> new ArrayList<>()
                    )
                    .add(mapped);

        }

        List<VanillaBiomeParameters> result =
                new ArrayList<>();

        for (Map.Entry<String, List<ClimateParameterPoint>> entry
                : grouped.entrySet()) {

            result.add(
                    new VanillaBiomeParameters(
                            entry.getKey(),
                            entry.getValue()
                    )
            );

        }

        return result;

    }

}