package be.odleift.yonder.client.clocks;

import be.odleift.yonder.client.YonderAstronomy;

public class YonderTimelineClocks {


    private static final double VANILLA_SUNSET_OFFSET = 784.0;

    public static long getSkyClockTicks() {
        double elevation = YonderAstronomy.getSunElevationDegrees();
        double tick =
                12000.0
                        - elevation * (6000.0 / 90.0);
        tick += VANILLA_SUNSET_OFFSET;
        while (tick < 0)
            tick += 24000;
        while (tick >= 24000)
            tick -= 24000;
        return Math.round(tick);
    }
}