package be.odleift.latitude.client.mixin;

import be.odleift.latitude.client.LatitudeAstronomy;
import net.minecraft.client.renderer.item.properties.numeric.CompassAngleState;
import net.minecraft.world.entity.ItemOwner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(CompassAngleState.class)
public class CompassAngleStateMixin {

    @Redirect(
            method = "getRotationTowardsCompassTarget",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/item/properties/numeric/CompassAngleState;getWrappedVisualRotationY(Lnet/minecraft/world/entity/ItemOwner;)F"
            )
    )
    private float latitude$flipCompassAtPole(ItemOwner owner) {

        float rotation = owner.getVisualRotationYInDegrees() / 360.0F;

        rotation = rotation % 1.0F;

        if (rotation < 0.0F)
            rotation += 1.0F;
        /*
         * After crossing the North or South pole,
         * geographic north is behind you.
         *
         * 0.5 = 180 degrees.
         */
        if (LatitudeAstronomy.isAcrossPole()) {
            rotation += 0.5F;
        }
        return rotation % 1.0F;
    }
}