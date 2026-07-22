package be.odleift.latitude.client.mixin;

import be.odleift.latitude.client.LatitudeAstronomy;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.util.ARGB;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.OptionalDouble;
import java.util.OptionalInt;

@Mixin(SkyRenderer.class)
public class SkyRendererSunriseMixin {

    @Final
    @Shadow
    private GpuBuffer sunriseBuffer;

    /**
     * @reason change the azimuth of the sun fan to the azimuth of the sun
     * @author odleift
     */
    @Overwrite
    public void renderSunriseAndSunset(
            PoseStack poseStack,
            float sunAngle,
            int sunriseAndSunsetColor
    ) {

        float alpha = ARGB.alphaFloat(sunriseAndSunsetColor);
        if (alpha <= 0.001F)
            return;
        poseStack.pushPose();
        // Vanilla correction
        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        float azimuth = (float) LatitudeAstronomy.getSunAzimuthDegrees();
        poseStack.mulPose(Axis.ZP.rotationDegrees(azimuth + 180.0F));

        Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
        modelViewStack.pushMatrix();
        modelViewStack.mul(poseStack.last().pose());
        modelViewStack.scale(1.0F, 1.0F, alpha);

        GpuBufferSlice dynamicTransforms =
                RenderSystem.getDynamicUniforms()
                        .writeTransform(
                                modelViewStack,
                                ARGB.vector4fFromARGB32(sunriseAndSunsetColor),
                                new Vector3f(),
                                new Matrix4f()
                        );

        GpuTextureView color =
                Minecraft.getInstance()
                        .getMainRenderTarget()
                        .getColorTextureView();

        GpuTextureView depth =
                Minecraft.getInstance()
                        .getMainRenderTarget()
                        .getDepthTextureView();

        try (RenderPass renderPass =
                     RenderSystem.getDevice()
                             .createCommandEncoder()
                             .createRenderPass(
                                     () -> "Sunrise sunset",
                                     color,
                                     OptionalInt.empty(),
                                     depth,
                                     OptionalDouble.empty()
                             )) {

            renderPass.setPipeline(RenderPipelines.SUNRISE_SUNSET);
            RenderSystem.bindDefaultUniforms(renderPass);
            renderPass.setUniform("DynamicTransforms", dynamicTransforms);
            renderPass.setVertexBuffer(0, this.sunriseBuffer);
            renderPass.draw(0, 18);
        }
        modelViewStack.popMatrix();
        poseStack.popPose();
    }
}