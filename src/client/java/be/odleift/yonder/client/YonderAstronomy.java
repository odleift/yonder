package be.odleift.yonder.client;

import net.minecraft.client.Minecraft;

public class YonderAstronomy {

    private static Minecraft mc() {
        return Minecraft.getInstance();
    }

    // SUN
    private static final double AXIAL_TILT_DEGREES = 23.44;
    private static final double AXIAL_TILT_RADIANS = Math.toRadians(AXIAL_TILT_DEGREES);

    //STARS
    public static float getSiderealRotationDegrees() {
        if (mc().level == null)
            return 0F;
        double rotation = mc().level.getGameTime() * 361.0 / 24000.0;
        return (float)(rotation % 360.0);}

    // CALENDAR
    private static final int ASTRONOMICAL_DAY_OFFSET = 0;

    public static int getDayOfYear() {
        if (mc().level == null)
            return 1;
        return (int)((mc().level.getGameTime() / 24000L + ASTRONOMICAL_DAY_OFFSET) % 365L) + 1;
    }

    public static String getTimeOfDay() {
        return formatTicks(getTimeOfDayTicks());
    }
    public static int getTimeOfDayTicks() {
        if (mc().level == null)
            return 0;
        return (int)(mc().level.getGameTime() % 24000L);
    }

    public static double getYearProgress() {
        if (mc().level == null)
            return 0.0;
        long gameTime = mc().level.getGameTime();
        long astronomicalTicks = gameTime + (long) ASTRONOMICAL_DAY_OFFSET * 24000L;
        return (astronomicalTicks % (365L * 24000L)) / (365.0 * 24000.0);
    }

    // PLANET SETTINGS
    public static final int BLOCKS_PER_HEMISPHERE = 5000;
    public static final int PLANET_HEIGHT_BLOCKS = BLOCKS_PER_HEMISPHERE * 4;
    public static final double SOLAR_DISTANCE_AU = 1.0;

    public static double getSolarDistanceAU() {
        return SOLAR_DISTANCE_AU;
    }

    public static int getBlocksPerHemisphere() {
        return BLOCKS_PER_HEMISPHERE;
    }

    /**
     * 1.0 = earthlike
     * 0.5 = planet at 0.5 AU (hot!)
     * 2.0 = planet at 2 AU (frozone!)
     */
    public static double getSolarDistanceFactor() {
        return SOLAR_DISTANCE_AU;
    }

    public static double getBiomeLatitudeScale() {
        return getSolarDistanceFactor();
    }

        public static double getPlanetCoordinate() {
        if (mc().player == null)
            return 0.0;
        double c = -mc().player.getZ() % PLANET_HEIGHT_BLOCKS;
        if (c < 0)
            c += PLANET_HEIGHT_BLOCKS;
        return c;
    }

    public static float getSkyTiltDegrees() {return (float)Math.toDegrees(getSkyTiltRadians());}
    public static double getSkyTiltRadians() {
        if (mc().player == null)
            return 0.0;
        return mc().player.getZ() * Math.PI / 2.0 / BLOCKS_PER_HEMISPHERE;
    }

    public static double getLatitudeDegrees() {return Math.toDegrees(getLatitudeRadians());}
    public static double getLatitudeRadians() {
        double p = getPlanetCoordinate();
        if (p <= BLOCKS_PER_HEMISPHERE) return p * Math.PI / 2.0 / BLOCKS_PER_HEMISPHERE;
        if (p <= 2 * BLOCKS_PER_HEMISPHERE) return Math.PI / 2.0 - (p - BLOCKS_PER_HEMISPHERE) * Math.PI / 2.0 / BLOCKS_PER_HEMISPHERE;
        if (p <= 3 * BLOCKS_PER_HEMISPHERE) return -(p - 2 * BLOCKS_PER_HEMISPHERE) * Math.PI / 2.0 / BLOCKS_PER_HEMISPHERE;
        return -Math.PI / 2.0 + (p - 3 * BLOCKS_PER_HEMISPHERE) * Math.PI / 2.0 / BLOCKS_PER_HEMISPHERE;
    }

    public static double worldZToBiomeLatitude(double worldZ) {

        double coordinate = (-worldZ) % PLANET_HEIGHT_BLOCKS;

        if (coordinate < 0)
            coordinate += PLANET_HEIGHT_BLOCKS;


        if (coordinate <= BLOCKS_PER_HEMISPHERE)
            return coordinate * 90.0 / BLOCKS_PER_HEMISPHERE;


        if (coordinate <= BLOCKS_PER_HEMISPHERE * 2)
            return (2 * BLOCKS_PER_HEMISPHERE - coordinate)
                    * 90.0 / BLOCKS_PER_HEMISPHERE;


        if (coordinate <= BLOCKS_PER_HEMISPHERE * 3)
            return (coordinate - 2 * BLOCKS_PER_HEMISPHERE)
                    * 90.0 / BLOCKS_PER_HEMISPHERE;


        return (4 * BLOCKS_PER_HEMISPHERE - coordinate)
                * 90.0 / BLOCKS_PER_HEMISPHERE;
    }

    // 1.0 = equator ; 0.0 = poles
    public static double getLatitudeFactor() {
        return 1.0 - Math.abs(getLatitudeRadians()) / (Math.PI / 2.0);
    }

    public static boolean isAcrossPole() {
        double coordinate = getPlanetCoordinate();
        return coordinate > BLOCKS_PER_HEMISPHERE && coordinate < 3 * BLOCKS_PER_HEMISPHERE;
    }

    // SUN
    public static float getSolarRotationDegrees() {
        return (float)(getTimeOfDayTicks() / 24000.0 * 360.0);
    }
    public static float getSolarDeclinationDegrees() {return (float) Math.toDegrees(getSolarDeclinationRadians());}
    public static double getSolarDeclinationRadians() {
        return AXIAL_TILT_RADIANS * Math.sin(getYearProgress() * Math.PI * 2.0);
    }

    public static boolean isPolarDay() {
        double c = -Math.tan(getLatitudeRadians()) * Math.tan(getSolarDeclinationRadians());
        return c < -1.0;
    }

    public static boolean isPolarNight() {
        double c = -Math.tan(getLatitudeRadians()) * Math.tan(getSolarDeclinationRadians());
        return c > 1.0;
    }

    public static double getHourAngleRadians() {
        double c = -Math.tan(getLatitudeRadians()) * Math.tan(getSolarDeclinationRadians());
        if (c < -1.0) return Math.PI;
        if (c > 1.0) return 0.0;
        return Math.acos(c);
    }

    public static double getCurrentHourAngleRadians() {
        double dayfraction = getTimeOfDayTicks() / 24000.0;
        return (dayfraction * 2.0 - 0.5) * Math.PI;
    }

    public static double getSunElevationDegrees() {

        double phi = getSkyTiltRadians();
        double delta = getSolarDeclinationRadians();
        double H = getCurrentHourAngleRadians();
        double h = Math.asin(Math.sin(-phi) * Math.sin(delta) + Math.cos(-phi) * Math.cos(delta) * Math.cos(H));
        return Math.toDegrees(h);
    }

    public static double getSunAzimuthDegrees() {return Math.toDegrees(getSunAzimuthRadians());}
    public static double getSunAzimuthRadians() {
        double phi = getLatitudeRadians();
        double delta = getSolarDeclinationRadians();
        double H = getCurrentHourAngleRadians();
        double A = Math.atan2(-Math.sin(H), Math.tan(delta) * Math.cos(phi) - Math.sin(phi) * Math.cos(H));
        if (A < 0)
            A += Math.PI * 2.0;
        return A;
    }

    public static double getSolarNoonAltitudeRadians() {
        return Math.PI / 2.0 - Math.abs(getLatitudeRadians() - getSolarDeclinationRadians());
    }
    public static double getSolarNoonAltitude() {return Math.toDegrees(getSolarNoonAltitudeRadians());}

    public static double getDayLengthHours() {
        if (isPolarDay())
            return 24.0;
        if (isPolarNight())
            return 0.0;
        return 24.0 * getHourAngleRadians() / Math.PI;
    }

    public static int getDayLengthTicks() {return (int) Math.round(24000.0 * getHourAngleRadians() / Math.PI);}

    private static final int SOLAR_NOON = 6000;

    public static int getSunriseTicks() {return SOLAR_NOON - getDayLengthTicks() / 2;}
    public static int getSunsetTicks() {return SOLAR_NOON + getDayLengthTicks() / 2;}

    private static double calculateHorizonAzimuthRadians(double H) {
        double phi = getLatitudeRadians();
        double delta = getSolarDeclinationRadians();
        double A = Math.atan2(-Math.sin(H), Math.tan(delta) * Math.cos(phi) - Math.sin(phi) * Math.cos(H));
        if (A < 0)
            A += Math.PI * 2.0;
        return A;
    }
    public static double getSunriseAzimuthRadians() {return calculateHorizonAzimuthRadians(-getHourAngleRadians());}
    public static double getSunriseAzimuthDegrees() {return Math.toDegrees(getSunriseAzimuthRadians());}
    public static double getSunsetAzimuthRadians() {return calculateHorizonAzimuthRadians(getHourAngleRadians());}
    public static double getSunsetAzimuthDegrees() {return Math.toDegrees(getSunsetAzimuthRadians());}

    // FORMATTING
    public static String formatTicks(int ticks) {
        double hours = (ticks / 1000.0 + 6.0) % 24.0;
        return formatClock(hours);
    }

    public static String formatClock(double hours) {
        int h = (int)Math.floor(hours);
        int m = (int)Math.round((hours - h) * 60.0);
        if (m == 60) {h++;m = 0;}
        h = ((h % 24) + 24) % 24;
        return String.format("%02d:%02d", h, m);
    }

    public static String formatAngle(double angle) {return String.format("%.1f°", angle);}
    public static String formatLatitude() {
        double lat = getLatitudeDegrees();
        return String.format("%.1f° %s", Math.abs(lat), lat >= 0 ? "N" : "S");
    }

    //PLAYER
    public static double getViewAzimuthDegrees() {
        if (mc().player == null)
            return 0.0;
        double yaw = mc().player.getYRot();
        return (yaw + 180.0 + 360.0) % 360.0;
    }

    public static double getViewElevationDegrees() {
        if (mc().player == null)
            return 0.0;
        return -mc().player.getXRot();
    }

}