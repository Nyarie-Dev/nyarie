package eu.nyarie.core.io.init;

import eu.nyarie.core.io.FilePath;
import lombok.Getter;

import java.nio.file.Path;
import java.util.Set;

@Getter
class InitFilePaths {
    static final Path ROOT = Path.of("init");
    static final FilePath<TerrainTypeCsvDto> TERRAIN_TYPES = new FilePath<>(ROOT.resolve("map", "terrain-types.csv"), TerrainTypeCsvDto.class);
    static final FilePath<RegionsCsvDto> REGIONS = new FilePath<>(ROOT.resolve("map", "regions.csv"), RegionsCsvDto.class);
    static final FilePath<RegionsPngDto> REGIONS_PNG = new FilePath<>(ROOT.resolve("map", "regions.png"), RegionsPngDto.class);

    /// Gets all the subpaths of the init file path as an [unmodifiable Set][java.util.Collections#unmodifiableSet(Set)].
    ///
    /// The subpaths are all the statically defined Paths of the [InitFilePaths] class except for [ROOT][#ROOT].
    /// @return An unmodifiable [Set] containing all the subpaths of the asset path
    public static Set<FilePath<?>> getSubpaths() {
        return Set.of(
                TERRAIN_TYPES,
                REGIONS
        );
    }

}
