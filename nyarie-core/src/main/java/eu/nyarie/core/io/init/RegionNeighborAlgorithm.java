package eu.nyarie.core.io.init;

import java.awt.image.BufferedImage;
import java.util.List;

/// Class containing the algorithm to determine the region neighbors
/// using the `regions.png`.
class RegionNeighborAlgorithm {

    private final BufferedImage regionImage;
    private final List<RegionsCsvDto> regions;

    public RegionNeighborAlgorithm(BufferedImage regionImage, List<RegionsCsvDto> regions) {
        this.regionImage = regionImage;
        this.regions = regions;
    }

    /// Runs the algorithm.
    ///
    /// The algorithm goes through each pixel of the region image and
    List<RegionWithNeighbors> run() {
        return List.of();
    }
}
