package be.odleift.yonder.client.mixin;

import be.odleift.yonder.client.accessor.ClimateTargetPointAccessor;
import net.minecraft.world.level.biome.Climate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Climate.TargetPoint.class)
public class ClimateTargetPointMixin implements ClimateTargetPointAccessor {

    @Unique
    private long yonder$offset = 0L;

    @Override
    public void yonder$setOffset(long offset) {
        this.yonder$offset = offset;
    }

    @Inject(
            method = "toParameterArray",
            at = @At("RETURN"),
            cancellable = true
    )
    private void yonder$replaceOffset(
            CallbackInfoReturnable<long[]> cir
    ) {
        long[] values = cir.getReturnValue();

        values[6] = yonder$offset;

        cir.setReturnValue(values);
    }
}