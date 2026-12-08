package de.ellpeck.actuallyadditions.mod.sack;

import de.ellpeck.actuallyadditions.mod.ActuallyAdditions;
import de.ellpeck.actuallyadditions.mod.components.ActuallyComponents;
import de.ellpeck.actuallyadditions.mod.util.ItemStackHandlerAA;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.item.ItemStack;
import de.ellpeck.actuallyadditions.mod.data.LegacySavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.level.saveddata.SavedData;
import net.neoforged.fml.util.thread.SidedThreadGroups;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.util.HashMap;
import java.util.Optional;
import java.util.UUID;

public class SackManager extends SavedData {
    private static final String NAME = ActuallyAdditions.MODID + "_sack_data";

    private static final SavedDataType<SackManager> TYPE = new SavedDataType<>(
            ActuallyAdditions.modLoc("sack_data"),
            level -> LegacySavedData.read(level, NAME)
                    .map(tag -> load(tag, level.registryAccess())).orElseGet(SackManager::new),
            level -> CompoundTag.CODEC.xmap(
                    tag -> load(tag, level.registryAccess()), manager -> manager.save(level.registryAccess())));

    private static final SackManager blankClient = new SackManager();

    private final HashMap<UUID, SackData> data = new HashMap<>();

    public SackManager() {
        super();
    }

    public static SackManager get() {
        var server = ServerLifecycleHooks.getCurrentServer();
        if (server != null && Thread.currentThread().getThreadGroup() == SidedThreadGroups.SERVER) {
            return server.overworld().getDataStorage().computeIfAbsent(TYPE);
        }
        return blankClient;
    }

    public Optional<SackData> getSack(UUID uuid) {
        if (data.containsKey(uuid))
            return Optional.of(data.get(uuid));
        return Optional.empty();
    }

    public SackData getOrCreateSack(UUID uuid) {
        return data.computeIfAbsent(uuid, id -> {
            setDirty();
            return new SackData(id);
        });
    }
    public void removeSack(UUID uuid) {
        getSack(uuid).ifPresent(backpack -> {
//            backpack.getOptional().invalidate();
            data.remove(uuid);
            setDirty();
        });
    }

    public Optional<IItemHandler> getCapability(UUID uuid) {
        if (data.containsKey(uuid))
            return data.get(uuid).getOptional();

        return Optional.empty();
    }

    public Optional<IItemHandler> getCapability(ItemStack stack) {
        if (stack.has(ActuallyComponents.UUID)) {
            UUID uuid = stack.get(ActuallyComponents.UUID);
            if (data.containsKey(uuid))
                return data.get(uuid).getOptional();
        }

        return Optional.empty();
    }

    public Optional<ItemStackHandlerAA> getHandler(ItemStack stack) {
        if (stack.has(ActuallyComponents.UUID)) {
            UUID uuid = stack.get(ActuallyComponents.UUID);
            if (data.containsKey(uuid))
                return Optional.of(data.get(uuid).getSpecialHandler());
        }

        return Optional.empty();
    }

    public Optional<SackData> getData(ItemStack stack) {
        if (stack.has(ActuallyComponents.UUID)) {
            UUID uuid = stack.get(ActuallyComponents.UUID);
            if (data.containsKey(uuid))
                return Optional.of(data.get(uuid));
        }

        return Optional.empty();
    }

    private static SackManager load(CompoundTag nbt, HolderLookup.Provider provider) {
        SackManager manager = new SackManager();
        for (var entry : nbt.getListOrEmpty("Sacks")) {
            if (entry instanceof CompoundTag sackTag) {
                SackData.fromNBT(sackTag, provider).ifPresent(sack -> manager.data.put(sack.getUuid(), sack));
            }
        }
        return manager;
    }

    private CompoundTag save(HolderLookup.Provider provider) {
        CompoundTag compound = new CompoundTag();
        ListTag sacks = new ListTag();
        data.values().forEach(sack -> sacks.add(sack.toNBT(provider)));
        compound.put("Sacks", sacks);
        return compound;
    }
}
