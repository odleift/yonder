package be.odleift.yonder.client.climate;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;

import java.util.List;

public final class YonderBiomePicker {

    private YonderBiomePicker() {
    }

    public static Holder<Biome> pick(
            Climate.TargetPoint vanillaTarget,
            int quartZ
    ) {

        MinecraftServer server = Minecraft.getInstance().getSingleplayerServer();
        if (server == null) {return null;}
        Climate.TargetPoint target = YonderTemperature.apply(vanillaTarget, quartZ);

        double latitude = YonderChunkLatitude.fromQuartZ(quartZ);

        List<YonderBiomeCandidate> candidates = YonderBiomeWrangler.getCandidates(latitude);

        long bestFitness = Long.MAX_VALUE;

        YonderBiomeCandidate bestBiome = null;

        for (YonderBiomeCandidate candidate : candidates) {
            List<Climate.ParameterPoint> points = YonderVanillaParameters.points(candidate.profile().biome());
            double penalty = (candidate.penalty() * 60_000_000L);
            for (Climate.ParameterPoint point : points) {
                long fitness = parameterDistance(point, target);
                fitness += penalty;

                if (fitness < bestFitness) {
                    bestFitness = fitness;
                    bestBiome = candidate;

                }
            }
        }

        if (bestBiome == null) {return null;}
        return YonderBiomeResolver.resolve(server, bestBiome.profile().biome());
    }

    private static long parameterDistance(
            Climate.ParameterPoint point,
            Climate.TargetPoint target
    ) {
        return Mth.square(point.temperature().distance(target.temperature()))
                        + Mth.square(point.humidity().distance(target.humidity()))
                        + Mth.square(point.continentalness().distance(target.continentalness()))
                        + Mth.square(point.erosion().distance(target.erosion()))
                        + Mth.square(point.depth().distance(target.depth()))
                        + Mth.square(point.weirdness().distance(target.weirdness()));
    }

}