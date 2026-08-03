package be.odleift.yonder.client.mixin;

import be.odleift.yonder.client.climate.*;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiNoiseBiomeSource.class)
public class MultiNoiseBiomeSourceMixin {

    @Inject(
            method = "getNoiseBiome(IIILnet/minecraft/world/level/biome/Climate$Sampler;)Lnet/minecraft/core/Holder;",
            at = @At("RETURN"),
            cancellable = true
    )
    private void yonder_pickBiome(
            int quartX,
            int quartY,
            int quartZ,
            Climate.Sampler sampler,
            CallbackInfoReturnable<Holder<Biome>> cir
    ) {

        Holder<Biome> vanillaBiome = cir.getReturnValue();
        Climate.TargetPoint target = sampler.sample(quartX, quartY, quartZ);
        double latitude =
                YonderChunkLatitude.fromQuartZ(quartZ);

        if (vanillaBiome.is(Biomes.RIVER)
                || vanillaBiome.is(Biomes.FROZEN_RIVER)) {

            if (latitude >= 80.0) {
                cir.setReturnValue(
                        YonderBiomeResolver.resolve(
                                Minecraft.getInstance()
                                        .getSingleplayerServer(),
                                Biomes.FROZEN_RIVER
                        )
                );
            } else {
                cir.setReturnValue(YonderBiomeResolver.resolve(Minecraft.getInstance().getSingleplayerServer(), Biomes.RIVER));
            }
            return;
        }

        if (vanillaBiome.is(Biomes.BEACH)
                || vanillaBiome.is(Biomes.SNOWY_BEACH)) {

            if (latitude >= 80.0) {
                cir.setReturnValue(YonderBiomeResolver.resolve(Minecraft.getInstance().getSingleplayerServer(), Biomes.SNOWY_BEACH)
                );
            } else {
                cir.setReturnValue(YonderBiomeResolver.resolve(Minecraft.getInstance().getSingleplayerServer(), Biomes.BEACH));
            }
            return;
        }

        if (isCave(vanillaBiome)) {
            cir.setReturnValue(vanillaBiome);
            return;
        }

        if (isOcean(vanillaBiome)) {
            boolean deep = isDeepOcean(vanillaBiome);
            double temperature = YonderTemperature.mixedTemperature(target, latitude);
            if (temperature >= 0.55) {
                cir.setReturnValue(
                        YonderBiomeResolver.resolve(Minecraft.getInstance().getSingleplayerServer(), deep ? Biomes.WARM_OCEAN : Biomes.WARM_OCEAN));
                return;
            }

            if (temperature >= 0.20) {
                cir.setReturnValue(YonderBiomeResolver.resolve(Minecraft.getInstance().getSingleplayerServer(), deep ? Biomes.DEEP_LUKEWARM_OCEAN : Biomes.LUKEWARM_OCEAN));
                return;
            }

            if (temperature >= -0.15) {
                cir.setReturnValue(YonderBiomeResolver.resolve(Minecraft.getInstance().getSingleplayerServer(), deep ? Biomes.DEEP_OCEAN : Biomes.OCEAN));
                return;
            }

            if (temperature >= -0.45) {
                cir.setReturnValue(YonderBiomeResolver.resolve(Minecraft.getInstance().getSingleplayerServer(), deep ? Biomes.DEEP_COLD_OCEAN : Biomes.COLD_OCEAN));
                return;
            }

            cir.setReturnValue(YonderBiomeResolver.resolve(Minecraft.getInstance().getSingleplayerServer(), deep ? Biomes.DEEP_FROZEN_OCEAN : Biomes.FROZEN_OCEAN)
            );
            return;
        }

        int warpedQuartZ = YonderLatitudeWarp.warpQuartZ(quartZ, target);
        Holder<Biome> biome = YonderBiomePicker.pick(target, warpedQuartZ);

        if (biome != null) {
            cir.setReturnValue(biome);
        }
        /* Climate.ParameterList<Holder<Biome>> list = ((MultiNoiseBiomeSourceAccessor) (Object) this) .getParameters() .map( p -> p, preset -> preset.value().parameters() ); YonderParameterDebugger.dump(list); */
    }

    private static boolean isOcean(Holder<Biome> biome) {
        return biome.is(Biomes.OCEAN)
                || biome.is(Biomes.DEEP_OCEAN)
                || biome.is(Biomes.COLD_OCEAN)
                || biome.is(Biomes.DEEP_COLD_OCEAN)
                || biome.is(Biomes.FROZEN_OCEAN)
                || biome.is(Biomes.DEEP_FROZEN_OCEAN)
                || biome.is(Biomes.LUKEWARM_OCEAN)
                || biome.is(Biomes.DEEP_LUKEWARM_OCEAN)
                || biome.is(Biomes.WARM_OCEAN);
    }

    private static boolean isDeepOcean(Holder<Biome> biome) {
        return biome.is(Biomes.DEEP_OCEAN)
                || biome.is(Biomes.DEEP_COLD_OCEAN)
                || biome.is(Biomes.DEEP_FROZEN_OCEAN)
                || biome.is(Biomes.DEEP_LUKEWARM_OCEAN);
    }

    private static boolean isCave(Holder<Biome> biome) {
        return biome.is(Biomes.LUSH_CAVES)
                || biome.is(Biomes.DRIPSTONE_CAVES)
                || biome.is(Biomes.DEEP_DARK);
    }

}