package eu.nyarie.core.io.init;

import java.util.Set;

/// Represents a single Region loaded from a [RegionsCsvDto]
/// including its neighboring regions, which were determined
/// using the `regions.png` file.
record RegionWithNeighbors(
        Integer id,
        String name,
        Integer terrainTypeId,
        Set<Integer> neighbors
) {

    RegionWithNeighbors(RegionsCsvDto regionsCsvDto, Set<Integer> neighbors) {
        this(
                regionsCsvDto.id(),
                regionsCsvDto.name(),
                regionsCsvDto.terrainTypeId(),
                neighbors
        );
    }
}
