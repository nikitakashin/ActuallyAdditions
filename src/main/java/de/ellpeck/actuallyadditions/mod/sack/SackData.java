package de.ellpeck.actuallyadditions.mod.sack;

import de.ellpeck.actuallyadditions.mod.tile.FilterSettings;
import de.ellpeck.actuallyadditions.mod.util.ItemStackHandlerAA;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.UUIDUtil;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import de.ellpeck.actuallyadditions.mod.ActuallyAdditions;
import net.neoforged.neoforge.items.IItemHandler;

import java.util.Optional;
import java.util.UUID;

//Mainly copied my backpacks into here for the sacks --Flanks255
public class SackData {
    public static final int SIZE = 28;
    private final UUID uuid;

    private final ItemStackHandlerAA inventory;
    private final Optional<IItemHandler> optional;

    public final Metadata meta = new Metadata();

    public Optional<IItemHandler> getOptional() {
        return optional;
    }

    public IItemHandler getHandler() {
        return inventory;
    }
    public ItemStackHandlerAA getSpecialHandler() {
        return inventory;
    }

    private final FilterSettings filter = new FilterSettings(4, false, false, false, false){
        @Override
        public void onContentsChanged() {
            super.onContentsChanged();
            SackManager.get().setDirty();
        }
    };

    public FilterSettings getFilter() {
        return filter;
    }

    public void updateAccessRecords(String player, long time) {
        if (meta.firstAccessedTime == 0) {
            meta.firstAccessedTime = time;
            meta.firstAccessedPlayer = player;
        }

        meta.setLastAccessedTime(time);
        meta.setLastAccessedPlayer(player);
    }

    public SackData(UUID uuid) {
        this.uuid = uuid;

        inventory = new ItemStackHandlerAA(SIZE) {
            @Override
            protected void onContentsChanged(int slot) {
                super.onContentsChanged(slot);

                SackManager.get().setDirty();
            }
        };
        optional = Optional.ofNullable(inventory);
    }

    public SackData(UUID uuid, CompoundTag incoming, HolderLookup.Provider provider) {
        this(uuid);
        try (var reporter = new ProblemReporter.ScopedCollector(ActuallyAdditions.LOGGER)) {
            ValueInput input = TagValueInput.create(reporter, provider, incoming);
            inventory.readInventory(input.childOrEmpty("Inventory"));
            input.child("Filter").ifPresent(filter::readFromNBT);
            input.child("Metadata").ifPresent(meta::read);
        }
    }

    public UUID getUuid() {
        return uuid;
    }

    public static Optional<SackData> fromNBT(CompoundTag nbt, HolderLookup.Provider provider) {
        return nbt.read("UUID", UUIDUtil.CODEC).map(uuid -> new SackData(uuid, nbt, provider));
    }

    public CompoundTag toNBT(HolderLookup.Provider provider) {
        try (var reporter = new ProblemReporter.ScopedCollector(ActuallyAdditions.LOGGER)) {
            TagValueOutput output = TagValueOutput.createWithContext(reporter, provider);
            output.store("UUID", UUIDUtil.CODEC, uuid);
            inventory.writeInventory(output.child("Inventory"));
            filter.writeToNBT(output.child("Filter"));
            meta.write(output.child("Metadata"));
            return output.buildResult();
        }
    }

    public static class Metadata {
        private String firstAccessedPlayer = "";

        private long firstAccessedTime = 0;
        private String lastAccessedPlayer = "";
        private long lastAccessedTime = 0;
        public long getLastAccessedTime() {
            return lastAccessedTime;
        }

        public void setLastAccessedTime(long lastAccessedTime) {
            this.lastAccessedTime = lastAccessedTime;
        }

        public String getLastAccessedPlayer() {
            return lastAccessedPlayer;
        }

        public void setLastAccessedPlayer(String lastAccessedPlayer) {
            this.lastAccessedPlayer = lastAccessedPlayer;
        }

        public long getFirstAccessedTime() {
            return firstAccessedTime;
        }

        public String getFirstAccessedPlayer() {
            return firstAccessedPlayer;
        }

        public void write(ValueOutput nbt) {
            nbt.putString("firstPlayer", firstAccessedPlayer);
            nbt.putLong("firstTime", firstAccessedTime);
            nbt.putString("lastPlayer", lastAccessedPlayer);
            nbt.putLong("lastTime", lastAccessedTime);

        }

        public void read(ValueInput nbt) {
            firstAccessedPlayer = nbt.getStringOr("firstPlayer", "");
            firstAccessedTime = nbt.getLongOr("firstTime", 0);
            lastAccessedPlayer = nbt.getStringOr("lastPlayer", "");
            lastAccessedTime = nbt.getLongOr("lastTime", 0);
        }
    }
}
