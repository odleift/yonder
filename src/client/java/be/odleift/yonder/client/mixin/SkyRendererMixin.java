package be.odleift.yonder.client.mixin;

import be.odleift.yonder.client.YonderAstronomy;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.world.level.MoonPhase;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import com.mojang.blaze3d.buffers.GpuBuffer;

@Mixin(SkyRenderer.class)
public class SkyRendererMixin {



    @Final@Shadow
    private void renderSun(
            float brightness,
            PoseStack poseStack
    ) {}

    @Final
    @Shadow
    private void renderMoon(
            MoonPhase phase,
            float brightness,
            PoseStack poseStack
    ) {}

    @Final
    @Shadow
    private void renderStars(
            float brightness,
            PoseStack poseStack
    ) {}

    @Final
    @Shadow
    private GpuBuffer bottomSkyBuffer;



    /**
     * @author odleift
     * @reason Replaces the vanilla sunrise/sunset fan so it follows yonder's
     * astronomical sun position instead of the vanilla timeline.
     */
    @Overwrite
    public void renderSunMoonAndStars(
            PoseStack poseStack,
            float sunAngle,
            float moonAngle,
            float starAngle,
            MoonPhase moonPhase,
            float rainBrightness,
            float starBrightness
    ) {

        //STARS
        poseStack.pushPose();
        // 3. yonder tilt of the entire celestial sphere
        poseStack.mulPose(Axis.XP.rotationDegrees(-YonderAstronomy.getSkyTiltDegrees()));
        // 2. Daily rotation of the earth (sidereal)
        poseStack.mulPose(Axis.ZP.rotationDegrees(YonderAstronomy.getSiderealRotationDegrees()));
        // draw stars
        this.renderStars(starBrightness, poseStack);
        poseStack.popPose();

        //SUN
        poseStack.pushPose();
        // 3. yonder tilt of the entire celestial sphere
        poseStack.mulPose(Axis.XP.rotationDegrees(-YonderAstronomy.getSkyTiltDegrees()));
        // 2. Daily rotation of the earth (synodic)
        poseStack.mulPose(Axis.ZP.rotationDegrees(YonderAstronomy.getSolarRotationDegrees()));
        // 1. Declination of the sun
        poseStack.mulPose(Axis.YP.rotationDegrees(YonderAstronomy.getSolarDeclinationDegrees()));
        // 0. Correction from Vanilla (zenith to eastern horizon)
        poseStack.mulPose(Axis.ZP.rotationDegrees(-90F));
        // draw sun
        this.renderSun(rainBrightness, poseStack);
        poseStack.popPose();

        //MOON
        poseStack.pushPose();
        // 3. yonder tilt of the entire celestial sphere
        poseStack.mulPose(Axis.XP.rotationDegrees(-YonderAstronomy.getSkyTiltDegrees()));
        // 2. Daily rotation of the earth (synodic)
        poseStack.mulPose(Axis.ZP.rotationDegrees(YonderAstronomy.getSolarRotationDegrees()+180F));
        // 0. Correction from Vanilla (zenith to eastern horizon)
        poseStack.mulPose(Axis.ZP.rotationDegrees(-90F));
        // draw moon
        this.renderMoon(moonPhase, rainBrightness, poseStack);
        poseStack.popPose();

        }
}