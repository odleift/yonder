package be.odleift.latitude.client.debug;

import be.odleift.latitude.client.LatitudeAstronomy;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugEntryCategory;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LightLayer;

public class LatitudeDayDebugEntry implements DebugScreenEntry {

    private static final String[] MONTHS = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
    private static final int[] MONTH_LENGTHS = {31,28,31,30,31,30,31,31,30,31,30,31};
    private String getCalendarDate(int dayOfYear) {
        int day = dayOfYear + 79;
        if (day > 365)
            day -= 365;
        int month = 0;
        while (day > MONTH_LENGTHS[month]) {
            day -= MONTH_LENGTHS[month];
            month++;}
        return MONTHS[month] + " " + day;
    }

    @Override
    public void display(
            DebugScreenDisplayer displayer,
            @Nullable Level serverOrClientLevel,
            @Nullable LevelChunk clientChunk,
            @Nullable LevelChunk serverChunk) {

        int day = LatitudeAstronomy.getDayOfYear();
        displayer.addLine("=== CALENDER ===");
        displayer.addLine("");
        displayer.addLine("Date " + getCalendarDate(day));
        displayer.addLine("Day " + day + "/365");

        if (Minecraft.getInstance().level != null) {
            long gameTime =
                    Minecraft.getInstance()
                            .level
                            .getGameTime();
            displayer.addLine("GameTime: " + gameTime);
            displayer.addLine("Game day: " + (gameTime / 24000L));
            displayer.addLine("Game tick: " + (gameTime % 24000L));
        }
        displayer.addLine("Latitude time: " + LatitudeAstronomy.getTimeOfDay());

        displayer.addLine("");
        displayer.addLine("=== LIGHT ===");

        if (Minecraft.getInstance().level != null
                && Minecraft.getInstance().player != null) {
            Level level = Minecraft.getInstance().level;
            BlockPos pos = Minecraft.getInstance().player.blockPosition();
            displayer.addLine("Sky light: " + level.getBrightness(LightLayer.SKY, pos));
            displayer.addLine("Block light: " + level.getBrightness(LightLayer.BLOCK, pos));
            displayer.addLine("Sky darken: " + level.getSkyDarken());
        }

        displayer.addLine("");
        displayer.addLine("=== PLANET ===");
        displayer.addLine(String.format("Latitude %.1f° %s", Math.abs(LatitudeAstronomy.getLatitudeDegrees()), LatitudeAstronomy.getLatitudeDegrees() >= 0 ? "N" : "S"));

        if (Minecraft.getInstance().player != null) {
            float biomeTemperature =
                    Minecraft.getInstance().player.level()
                            .getBiome(Minecraft.getInstance().player.blockPosition())
                            .value()
                            .getBaseTemperature();
            displayer.addLine(String.format("Biome temperature: %.2f", biomeTemperature));
            displayer.addLine(String.format("Player Z: %.1f", Minecraft.getInstance().player.getZ()));
            displayer.addLine(String.format("Planet coord: %.1f", LatitudeAstronomy.getPlanetCoordinate()));
            displayer.addLine(String.format("Latitude: %.1f", LatitudeAstronomy.getLatitudeDegrees()));
        }

        displayer.addLine("");
        displayer.addLine("=== SUN ===");
        displayer.addLine(String.format("Declination %+.2f°", LatitudeAstronomy.getSolarDeclinationDegrees()));
        displayer.addLine(String.format("Sun elevation: %.1f°", LatitudeAstronomy.getSunElevationDegrees()));
        displayer.addLine(String.format("Sun azimuth: %.1f°", LatitudeAstronomy.getSunAzimuthDegrees()));

        displayer.addLine("");
        displayer.addLine("View azimuth: " + LatitudeAstronomy.formatAngle(LatitudeAstronomy.getViewAzimuthDegrees()));
        displayer.addLine("View elevation: " + LatitudeAstronomy.formatAngle(LatitudeAstronomy.getViewElevationDegrees()));
        displayer.addLine("Δ Azimuth: " + LatitudeAstronomy.formatAngle(LatitudeAstronomy.getViewAzimuthDegrees() - LatitudeAstronomy.getSunAzimuthDegrees()));
        displayer.addLine("Δ Elevation: " + LatitudeAstronomy.formatAngle(LatitudeAstronomy.getViewElevationDegrees() - LatitudeAstronomy.getSunElevationDegrees()));

        displayer.addLine("");
        displayer.addLine("Sunrise: " + LatitudeAstronomy.formatTicks(LatitudeAstronomy.getSunriseTicks()));
        displayer.addLine("Sunset: " + LatitudeAstronomy.formatTicks(LatitudeAstronomy.getSunsetTicks()));
        displayer.addLine("Day length: " + LatitudeAstronomy.formatClock(LatitudeAstronomy.getDayLengthHours()));

        displayer.addLine("");
        displayer.addLine(String.format("Sunrise azimuth: %.1f°", LatitudeAstronomy.getSunriseAzimuthDegrees()));
        displayer.addLine(String.format("Sunset azimuth: %.1f°", LatitudeAstronomy.getSunsetAzimuthDegrees()));

        displayer.addLine("");
        displayer.addLine(String.format("Culmination: %.1f°", LatitudeAstronomy.getSolarNoonAltitude()));

        displayer.addLine("");
        displayer.addLine("Polar day " + (LatitudeAstronomy.isPolarDay() ? "Yes" : "No"));
        displayer.addLine("Polar night " + (LatitudeAstronomy.isPolarNight() ? "Yes" : "No"));
    }

    @Override
    public DebugEntryCategory category() {
        return DebugEntryCategory.SCREEN_TEXT;
    }

}