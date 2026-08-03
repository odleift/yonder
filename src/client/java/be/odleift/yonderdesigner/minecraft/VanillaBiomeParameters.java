package be.odleift.yonderdesigner.minecraft;

import java.util.List;

public record VanillaBiomeParameters(
        String biome,
        List<ClimateParameterPoint> points
) {
}