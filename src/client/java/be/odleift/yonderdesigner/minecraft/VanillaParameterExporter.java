package be.odleift.yonderdesigner.minecraft;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class VanillaParameterExporter {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    "Yonder Vanilla Parameter Exporter"
            );

    private static final Path EXPORT_PATH =
            Path.of(
                    "yonder",
                    "vanilla_parameter_points2.json"
            );

    private VanillaParameterExporter() {
    }

    public static boolean exists() {

        boolean exists =
                Files.exists(
                        EXPORT_PATH
                );

        LOGGER.info(
                "Yonder parameter export path: {}",
                EXPORT_PATH.toAbsolutePath()
        );

        LOGGER.info(
                "Yonder parameter export exists: {}",
                exists
        );

        return exists;

    }

    public static void export(
            List<VanillaBiomeParameters> biomes
    ) {

        LOGGER.info(
                "Exporting {} biome groups",
                biomes.size()
        );

        try {

            Path parent =
                    EXPORT_PATH.getParent();

            if (parent != null) {

                Files.createDirectories(
                        parent
                );

            }

            ObjectMapper mapper =
                    new ObjectMapper();

            mapper.enable(
                    SerializationFeature.INDENT_OUTPUT
            );

            mapper.writeValue(
                    EXPORT_PATH.toFile(),
                    biomes
            );

            LOGGER.info(
                    "Vanilla climate parameter export complete"
            );

            LOGGER.info(
                    "Created file: {}",
                    EXPORT_PATH.toAbsolutePath()
            );

        } catch (IOException exception) {

            LOGGER.error(
                    "Could not export vanilla climate parameter points",
                    exception
            );

            throw new RuntimeException(
                    exception
            );

        }

    }

}