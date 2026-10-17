package eu.nyarie.core.io.mod;

import java.nio.file.Path;

//TODO create actual classes for these
public class ModDirectory {
    public String getName() {
        return "Mod";
    }

    public Path getRootDirectory() {
        return null;
    }

    @Override
    public String toString() {
        return getName();
    }
}
