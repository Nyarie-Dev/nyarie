package eu.nyarie.core.io.init;

import java.util.Set;

/// Represents a single Region loaded from a [RegionsCsvDto]
/// including its neighboring regions, which were determined
/// using the `regions.png` file.
record RegionWithNeighbors(
        Integer id,
        Integer red,
        Integer green,
        Integer blue,
        String name,
        Integer terrainTypeId,
        Set<Integer> neighbors
) {
}
