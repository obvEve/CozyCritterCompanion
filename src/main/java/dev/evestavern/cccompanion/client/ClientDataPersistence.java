package dev.evestavern.cccompanion.client;

import dev.evestavern.cccompanion.CompanionMod;
import net.neoforged.fml.loading.FMLPaths;

import java.io.File;
import java.nio.file.Path;

public class ClientDataPersistence {
    public static final Path gameLocalPath = FMLPaths.GAMEDIR.get().resolve("local");
    public static final Path localCompanionPath = gameLocalPath.resolve(CompanionMod.MODID);

    private final File file;

    public ClientDataPersistence(String fileName) {
        file = localCompanionPath.resolve(fileName).toFile();
    }

    public void Save() {
    }
}
