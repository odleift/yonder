package be.odleift.yonder.client.climate;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.biome.Biome;

public final class YonderBiomeResolver {

    private YonderBiomeResolver() {
    }

    public static Holder<Biome> resolve(
            MinecraftServer server,
            ResourceKey<Biome> biome
    ) {

        RegistryAccess access = server.registryAccess();

        Registry<Biome> registry =
                access.lookupOrThrow(Registries.BIOME);

        return registry.getOrThrow(biome);

    }

}