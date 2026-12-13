package eu.nyarie.core.io.init;

import eu.nyarie.core.io.FileLoader;
import eu.nyarie.core.io.installation.InstallationDirectory;
import eu.nyarie.core.io.mod.ModDirectory;

import java.util.List;

/// Class responsible for initializing the game map.
///
/// This process can be broken down into the following steps:
/// 1. Determine the last directory in the load order that holds map data
/// 2. Load relevant map files from said directory
/// 3. Initialize the map using data from the loaded files
/// 4. Write the map data into a final `/assets/map/map.json` file in the [eu.nyarie.core.io.installation.InstallationDirectory].
///
/// ## 1. Determine map init directory
/// The first step for initializing the map is to decide which files we want to use
/// in order to create it. For this, we first look at the load order from lowest to highest
/// (first the installation dir, then the mods) and look for our map init files. The *last*
/// directory containing *all* needed files will be chosen as the map init directory.
///
/// The files needed to initialize the map are:
/// 1. `init/map/terrain-types.csv`
/// 2. `init/map/regions.csv`
/// 3. `init/map/regions.png`
///
/// ## 2. File content
///
/// The content of the above-mentioned files must follow a strict schema.
/// ##### 1. `terrain-types.csv`
/// A CSV file with the following columns:
/// ```csv
/// id(number),name(text),moveIntoDuration(number)
/// ```
///
/// ##### 2. `regions.csv`
/// A CSV file with the following columns:
/// ```csv
/// id(number),red(number),green(number),blue(number),name(string),terrainTypeId(number)
/// ```
/// ##### 3. `regions.png`
/// A PNG file that is a visual representation of the region map. Each region should be
/// colored in a unique RGB value.
///
/// An algorithm then runs over this image and links the regions to their associated RGB value
/// as defined in `regions.csv`. Then, the algorithm checks which regions are adjacent to each other,
/// therefore finding out the region neighbors.
///
/// ## 3. Final `map.json`
/// After all the map has been initialized by reading all terrain types, regions, and calculating
/// region neighbors, a final `map.json` file is written, containing *all* the information about
/// the map.
///
/// This file serves as a cache for engine restarts, so the entire map initialization process
/// can be skipped.
public class MapInitializer {

    private final InstallationDirectory installationDirectory;
    private final List<ModDirectory> modDirectories;
    private final MapDataLoader mapDataLoader;

    public MapInitializer(InstallationDirectory installationDirectory, List<ModDirectory> modDirectories, FileLoader fileLoader) {
        this(installationDirectory, modDirectories, new MapDataLoader(fileLoader));
    }


    MapInitializer(InstallationDirectory installationDirectory, List<ModDirectory> modDirectories, MapDataLoader mapDataLoader) {
        this.installationDirectory = installationDirectory;
        this.modDirectories = List.copyOf(modDirectories);
        this.mapDataLoader = mapDataLoader;
    }

    /// Looks for a `/assets/map/map.json` file and tries to load its data.
    ///
    /// If no such file was found yet, the `terrain-types.csv`, `regions.csv`, and `regions.png` (in this order) are
    /// loaded in the workflow described in the docs of [MapInitializer].
    /// @see MapInitializer
    public void load() {

    }
}
