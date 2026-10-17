package eu.nyarie.core.io.init;

import eu.nyarie.core.io.FileDto;

import java.awt.image.BufferedImage;

/// Holds a [BufferedImage] that is supposed to hold the content of [InitFilePaths#REGIONS_PNG].
public record RegionsPngDto(
        BufferedImage png
) implements FileDto {

}
