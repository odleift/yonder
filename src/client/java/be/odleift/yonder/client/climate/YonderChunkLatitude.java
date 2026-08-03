package be.odleift.yonder.client.climate;

import be.odleift.yonder.client.YonderAstronomy;

public final class YonderChunkLatitude {

    private YonderChunkLatitude() {
    }

    public static double fromQuartZ(int quartZ) {
        return fromBlockZ(quartZ * 4);
    }

    public static double fromBlockZ(int blockZ) {
        int hemisphere = YonderAstronomy.getBlocksPerHemisphere();
        int planetHeight = hemisphere * 4;
        double p = (-blockZ) % planetHeight;

        if (p < 0) {p += planetHeight;}

        double latitude;

        if (p <= hemisphere) {
            latitude = p * 90.0 / hemisphere;
        } else if (p <= hemisphere * 2) {
            latitude = 90.0 - (p - hemisphere) * 90.0 / hemisphere;
        } else if (p <= hemisphere * 3) {
            latitude = (p - hemisphere * 2) * 90.0 / hemisphere;
        } else {
            latitude = 90.0 - (p - hemisphere * 3) * 90.0 / hemisphere;
        }

        return latitude;

    }

}