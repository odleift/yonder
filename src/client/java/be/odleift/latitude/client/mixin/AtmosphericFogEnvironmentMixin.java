package be.odleift.latitude.client.mixin;

import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import be.odleift.latitude.client.LatitudeAstronomy;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Overwrite;



@Mixin(AtmosphericFogEnvironment.class)
public class AtmosphericFogEnvironmentMixin {

    private static int Latitude$applyWeatherDarken(int color, float rainLevel, float thunderLevel) {

        if (rainLevel > 0.0F) {
            float rainColorModifier = 1.0F - rainLevel * 0.5F;
            float rainBlueColorModifier = 1.0F - rainLevel * 0.4F;

            color = ARGB.scaleRGB(
                    color,
                    rainColorModifier,
                    rainColorModifier,
                    rainBlueColorModifier
            );
        }

        if (thunderLevel > 0.0F) {
            color = ARGB.scaleRGB(
                    color,
                    1.0F - thunderLevel * 0.5F
            );
        }

        return color;
    }


    /**
     * @reason orient the fog and glow effects towards the azimuth of the sun
     * @author odleift
     */
    @Overwrite
public int getBaseColor(
        ClientLevel level,
        Camera camera,
        int renderDistance,
        float partialTicks
) {

    int fogColor =
            (Integer) camera.attributeProbe()
                    .getValue(EnvironmentAttributes.FOG_COLOR, partialTicks);

    if (renderDistance >= 4) {

        double azimuth = Math.toRadians(-LatitudeAstronomy.getSunAzimuthDegrees() - 180.0F);

        float sunX = (float) Math.sin(azimuth);
        float sunZ = (float) Math.cos(azimuth);

        Vector3fc forwardVector =
                camera.isPanoramicMode()
                        ? camera.panoramicForwards()
                        : camera.forwardVector();

        float lookingAtTheSunFactor = forwardVector.dot(sunX, 0.0F, sunZ);

        if (lookingAtTheSunFactor > 0.0F) {

            int color =
                    (Integer) camera.attributeProbe()
                            .getValue(
                                    EnvironmentAttributes.SUNRISE_SUNSET_COLOR,
                                    partialTicks
                            );

            float alpha = ARGB.alphaFloat(color);

            if (alpha > 0.0F) {

                fogColor =
                        ARGB.srgbLerp(
                                lookingAtTheSunFactor * alpha,
                                fogColor,
                                ARGB.opaque(color)
                        );
            }
        }
    }

    int skyColor =
            (Integer) camera.attributeProbe()
                    .getValue(EnvironmentAttributes.SKY_COLOR, partialTicks);

    skyColor =
            Latitude$applyWeatherDarken(
                    skyColor,
                    level.getRainLevel(partialTicks),
                    level.getThunderLevel(partialTicks)
            );

    float skyFogEnd =
            Math.min(
                    (Float) camera.attributeProbe()
                            .getValue(
                                    EnvironmentAttributes.SKY_FOG_END_DISTANCE,
                                    partialTicks
                            ) / 16.0F,
                    renderDistance
            );

    float skyColorMixFactor =
            Mth.clampedLerp(
                    skyFogEnd / 32.0F,
                    0.25F,
                    1.0F
            );

    skyColorMixFactor =
            1.0F - (float) Math.pow(skyColorMixFactor, 0.25);

    return ARGB.srgbLerp(skyColorMixFactor, fogColor, skyColor);

}}