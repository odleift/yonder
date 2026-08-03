package be.odleift.yonder.client.climate;

import be.odleift.yonderdesigner.minecraft.VanillaBiomeParameters;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class YonderVanillaParameters {

    private static final Map<ResourceKey<Biome>, List<Climate.ParameterPoint>> PARAMETERS =
            new HashMap<>();

    static {

        ObjectMapper mapper = new ObjectMapper();

        try (InputStream input =
                     YonderVanillaParameters.class.getResourceAsStream("/assets/yonder/vanilla_parameter_points.json")) {

            if (input == null) {
                throw new IllegalStateException("Missing vanilla_parameter_points.json");}

            List<VanillaBiomeParameters> biomes =
                    mapper.readValue(input, new TypeReference<List<VanillaBiomeParameters>>() {});

            for (VanillaBiomeParameters biome : biomes) {
                Identifier id = Identifier.tryParse(biome.biome());
                if (id == null) {
                    continue;
                }
                ResourceKey<Biome> key = ResourceKey.create(Registries.BIOME, id);
                PARAMETERS.put(key, biome.points().stream().map(point -> point.toParameterPoint()).toList());
            }
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    private YonderVanillaParameters() {
    }
    public static List<Climate.ParameterPoint> points(
            ResourceKey<Biome> biome
    ) {
        return PARAMETERS.getOrDefault(biome, List.of());

    }

}