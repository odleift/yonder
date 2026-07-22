package be.odleift.latitude.client.mixin;

import be.odleift.latitude.client.debug.LatitudeDayDebugEntry;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugScreenEntries.class)
public class DebugScreenEntriesMixin {

    @Inject(method = "<clinit>", at = @At("TAIL")
    )
    private static void latitude$registerDebugEntry(
            CallbackInfo ci
    ) {
        DebugScreenEntries.register(Identifier.fromNamespaceAndPath("latitude", "day"), new LatitudeDayDebugEntry());

    }
}