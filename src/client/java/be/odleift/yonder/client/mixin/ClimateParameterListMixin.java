package be.odleift.yonder.client.mixin;

import be.odleift.yonderdesigner.minecraft.VanillaBiomeParameters;
import be.odleift.yonderdesigner.minecraft.VanillaParameterExporter;
import be.odleift.yonderdesigner.minecraft.VanillaParameterMapper;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.level.biome.Climate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.List;


@Mixin(Climate.ParameterList.class)
public class ClimateParameterListMixin {

    @Inject(
            method = "<init>",
            at = @At("TAIL")
    )
    private void exportVanillaParameters(List<Pair<Climate.ParameterPoint, ?>> values, CallbackInfo ci) {
        if (VanillaParameterExporter.exists()) {
            return;
        }
        List<VanillaBiomeParameters> biomes = VanillaParameterMapper.map(values);
        VanillaParameterExporter.export(biomes);

    }
}