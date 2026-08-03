package be.odleift.yonder.client.climate;

import net.minecraft.world.level.biome.Climate;

public final class YonderLatitudeWarp {


    private static final double MAX_LATITUDE_SHIFT = 15.0;

    private YonderLatitudeWarp() {
    }

    public static int warpQuartZ(
            int quartZ,
            Climate.TargetPoint target
    ) {
        double latitude = YonderChunkLatitude.fromQuartZ(quartZ);
        double continentalness = Climate.unquantizeCoord(target.continentalness());
        double shift = Math.max(0.0, continentalness) * MAX_LATITUDE_SHIFT;
        double warpedLatitude = latitude + shift;
        warpedLatitude = Math.max(0.0, Math.min(90.0, warpedLatitude));
        return quartZFromLatitude(quartZ, warpedLatitude);
    }
    private static int quartZFromLatitude(
            int originalQuartZ,
            double warpedLatitude
    ) {
        double originalLatitude = YonderChunkLatitude.fromQuartZ(originalQuartZ);
        double deltaLatitude = warpedLatitude - originalLatitude;
        int blocksPerHemisphere = be.odleift.yonder.client.YonderAstronomy.getBlocksPerHemisphere();
        double blocksPerDegree = (double) blocksPerHemisphere / 90.0;
        int deltaBlocks = (int) Math.round(deltaLatitude * blocksPerDegree);
        return originalQuartZ - deltaBlocks / 4;
    }
}