package be.odleift.yonder.client.climate;

import net.minecraft.world.level.biome.Climate;

public final class YonderTemperature {


    private static final double NOISE_STRENGTH = 0.35;

    private static final double LATITUDE_STEEPNESS = 2.5;

    private YonderTemperature() {
    }

    public static Climate.TargetPoint apply(
            Climate.TargetPoint vanilla,
            int quartZ
    ) {
        double latitude = YonderChunkLatitude.fromQuartZ(quartZ);
        double mixed = mixedTemperature(vanilla, latitude);
        return new Climate.TargetPoint(
                Climate.quantizeCoord((float) mixed),
                vanilla.humidity(),
                vanilla.continentalness(),
                vanilla.erosion(),
                vanilla.depth(),
                vanilla.weirdness());
    }

    private static double temperatureFromLatitude(
            double latitude
    ) {
        latitude = Math.max(0.0, Math.min(90.0, latitude));
        double x = latitude / 90.0;
        return Math.tanh((0.5 - x) * LATITUDE_STEEPNESS);
    }

    public static double mixedTemperature(
            Climate.TargetPoint vanilla,
            double latitude
    ) {
        double latitudeTemperature = temperatureFromLatitude(latitude);
        double vanillaTemperature = Climate.unquantizeCoord(vanilla.temperature());
        return latitudeTemperature + (vanillaTemperature - latitudeTemperature) * NOISE_STRENGTH;
    }

}