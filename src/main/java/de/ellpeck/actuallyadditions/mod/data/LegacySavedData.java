package de.ellpeck.actuallyadditions.mod.data;

import de.ellpeck.actuallyadditions.mod.ActuallyAdditions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelResource;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public final class LegacySavedData {
    private LegacySavedData() {}

    public static Optional<CompoundTag> read(@Nullable ServerLevel level, String name) {
        if (level == null) return Optional.empty();

        Path root = level.getServer().getWorldPath(LevelResource.ROOT);
        var dimension = level.dimension();
        Path oldLevel = dimension == Level.OVERWORLD ? root : dimension == Level.NETHER ? root.resolve("DIM-1")
                : dimension == Level.END ? root.resolve("DIM1") : dimension.identifier().resolveAgainst(root.resolve("dimensions"));
        Path file = oldLevel.resolve("data").resolve(name + ".dat");
        if (!Files.isRegularFile(file)) return Optional.empty();

        try {
            return NbtIo.readCompressed(file, NbtAccounter.unlimitedHeap()).getCompound("data");
        } catch (IOException e) {
            ActuallyAdditions.LOGGER.error("Cannot read old save data in {}", file, e);
            return Optional.empty();
        }
    }
}
