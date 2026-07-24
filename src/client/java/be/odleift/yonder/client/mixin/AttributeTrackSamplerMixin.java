package be.odleift.yonder.client.mixin;

import be.odleift.yonder.client.clocks.YonderTimelineClocks;
import net.minecraft.world.timeline.AttributeTrackSampler;
import net.minecraft.world.clock.ClockManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AttributeTrackSampler.class)
public abstract class AttributeTrackSamplerMixin {

    @Shadow
    @Final
    private ClockManager clockManager;

    @Redirect(
            method = "applyTimeBased",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/clock/ClockManager;getTotalTicks(Lnet/minecraft/core/Holder;)J"
            )
    )
    private long yonder$useAstronomicalTimeline(
            ClockManager manager,
            net.minecraft.core.Holder<?> clock
    ) {
        return YonderTimelineClocks.getSkyClockTicks();
    }
}