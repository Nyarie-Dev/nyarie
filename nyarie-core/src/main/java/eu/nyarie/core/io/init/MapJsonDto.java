package eu.nyarie.core.io.init;

import java.util.List;

/// The DTO representation of the `map.json` file that contains all the
/// map data
record MapJsonDto(
        List<TerrainTypeCsvDto> terrainTypes,
        List<RegionWithNeighbors> regions
) {
}
