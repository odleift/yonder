package be.odleift.yonder.client.climate;

import be.odleift.yonder.client.YonderAstronomy;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;

public class YonderBiomeProfile {

    private final ResourceKey<Biome> biome;

    public final double preferredLatitude;
    private final double latitudeSpread;

    public YonderBiomeProfile(
            ResourceKey<Biome> biome,
            double preferredLatitude,
            double latitudeSpread
    ) {
        this.biome = biome;
        this.preferredLatitude = preferredLatitude;
        this.latitudeSpread = latitudeSpread;
    }

    public ResourceKey<Biome> biome() {
        return biome;
    }

    public double shiftedLatitude() {
        return preferredLatitude * YonderAstronomy.getSolarDistanceAU();
    }

    public double shiftedSpread() {
        return latitudeSpread * YonderAstronomy.getSolarDistanceAU();
    }

    public boolean matches(double latitude) {
        return Math.abs(latitude - shiftedLatitude())
                <= shiftedSpread();
    }

    public double weight(double latitude) {

        double distance = Math.abs(latitude - shiftedLatitude());
        double spread = shiftedSpread() * 3;
        if (distance >= spread) return 0.0;
        return 1.0 - distance / spread;
    }

    public double latitudePenalty(double latitude) {
        return 1.0 - weight(latitude);
    }

    public double preferredLatitude() {
        return preferredLatitude;
    }
    public double getLatitudeSpread() {
        return latitudeSpread;
    }

}