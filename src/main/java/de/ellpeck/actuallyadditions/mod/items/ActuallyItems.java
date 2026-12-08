/*
 * This file ("InitItems.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.items;

import com.google.common.collect.ImmutableSet;
import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import de.ellpeck.actuallyadditions.api.ActuallyTags;
import de.ellpeck.actuallyadditions.mod.ActuallyAdditions;
import de.ellpeck.actuallyadditions.mod.blocks.AABlockItem;
import de.ellpeck.actuallyadditions.mod.blocks.ActuallyBlocks;
import de.ellpeck.actuallyadditions.mod.items.base.ItemBase;
import de.ellpeck.actuallyadditions.mod.items.base.ItemEnergy;
import de.ellpeck.actuallyadditions.mod.items.lens.ItemLens;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.FuelValues;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.Nullable;

import org.jspecify.annotations.NonNull;
import java.util.Set;
import java.util.function.Supplier;

public final class ActuallyItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ActuallyAdditions.MODID);

    // MISC ITEMS
    public static final DeferredItem<ItemBase> CANOLA = ITEMS.registerItem("canola", ItemBase::new);
    public static final DeferredItem<ItemCoffee> COFFEE_CUP = ITEMS.registerItem("coffee_cup", ItemCoffee::new);
    public static final DeferredItem<ItemBase> RING = ITEMS.registerItem("ring", ItemBase::new);
    public static final DeferredItem<ItemBase> BASIC_COIL = ITEMS.registerItem("basic_coil", ItemBase::new);
    public static final DeferredItem<ItemBase> ADVANCED_COIL = ITEMS.registerItem("advanced_coil", ItemBase::new);
    public static final DeferredItem<ItemBase> RICE = ITEMS.registerItem("rice", ItemBase::new);
    public static final DeferredItem<ItemBase> RICE_DOUGH = ITEMS.registerItem("rice_dough", ItemBase::new);
    public static final DeferredItem<ItemBase> TINY_COAL = ITEMS.registerItem("tiny_coal", props -> new ItemBase(props) {
        @Override
        public int getBurnTime(@NonNull ItemStack itemStack, @Nullable RecipeType<?> recipeType, FuelValues fuelValues) {
            return 200;
        }
    });
    public static final DeferredItem<ItemBase> TINY_CHARCOAL = ITEMS.registerItem("tiny_charcoal", props -> new ItemBase(props) {
        @Override
        public int getBurnTime(@NonNull ItemStack itemStack, @Nullable RecipeType<?> recipeType, FuelValues fuelValues) {
            return 200;
        }
    });
    public static final DeferredItem<ItemBase> RICE_SLIMEBALL = ITEMS.registerItem("rice_slimeball", ItemBase::new);
    public static final DeferredItem<ItemBase> EMPTY_CUP = ITEMS.registerItem("empty_cup", ItemBase::new);
    public static final DeferredItem<ItemBase> BATS_WING = ITEMS.registerItem("bats_wing", ItemBase::new);
    public static final DeferredItem<ItemBase> DRILL_CORE = ITEMS.registerItem("drill_core", ItemBase::new);
    public static final DeferredItem<ItemBase> LENS = ITEMS.registerItem("lens", ItemBase::new);
    public static final DeferredItem<ItemBase> ENDER_STAR = ITEMS.registerItem("ender_star", props -> new ItemBase(props) {
        @Override
        public boolean isFoil(@NonNull ItemStack pStack) {
            return true;
        }
    });
    public static final DeferredItem<CanolaSeed> CRYSTALLIZED_CANOLA_SEED = ITEMS.registerItem("crystallized_canola_seed", props -> new CanolaSeed(props, false));
    public static final DeferredItem<CanolaSeed> EMPOWERED_CANOLA_SEED = ITEMS.registerItem("empowered_canola_seed", props -> new CanolaSeed(props, true));

    // SHARDS
    public static final DeferredItem<ItemBase> RESTONIA_CRYSTAL_SHARD = ITEMS.registerItem("restonia_crystal_shard", ItemBase::new);
    public static final DeferredItem<ItemBase> PALIS_CRYSTAL_SHARD = ITEMS.registerItem("palis_crystal_shard", ItemBase::new);
    public static final DeferredItem<ItemBase> DIAMATINE_CRYSTAL_SHARD = ITEMS.registerItem("diamatine_crystal_shard", ItemBase::new);
    public static final DeferredItem<ItemBase> VOID_CRYSTAL_SHARD = ITEMS.registerItem("void_crystal_shard", ItemBase::new);
    public static final DeferredItem<ItemBase> EMERADIC_CRYSTAL_SHARD = ITEMS.registerItem("emeradic_crystal_shard", ItemBase::new);
    public static final DeferredItem<ItemBase> ENORI_CRYSTAL_SHARD = ITEMS.registerItem("enori_crystal_shard", ItemBase::new);

    // CRYSTALS
    public static final DeferredItem<ItemCrystal> RESTONIA_CRYSTAL = ITEMS.registerItem("restonia_crystal", props -> new ItemCrystal(props, false));
    public static final DeferredItem<ItemCrystal> PALIS_CRYSTAL = ITEMS.registerItem("palis_crystal", props -> new ItemCrystal(props, false));
    public static final DeferredItem<ItemCrystal> DIAMATINE_CRYSTAL = ITEMS.registerItem("diamatine_crystal", props -> new ItemCrystal(props, false));
    public static final DeferredItem<ItemCrystal> VOID_CRYSTAL = ITEMS.registerItem("void_crystal", props -> new ItemCrystal(props, false));
    public static final DeferredItem<ItemCrystal> EMERADIC_CRYSTAL = ITEMS.registerItem("emeradic_crystal", props -> new ItemCrystal(props, false));
    public static final DeferredItem<ItemCrystal> ENORI_CRYSTAL = ITEMS.registerItem("enori_crystal", props -> new ItemCrystal(props, false));

    public static final DeferredItem<ItemCrystal> EMPOWERED_RESTONIA_CRYSTAL = ITEMS.registerItem("empowered_restonia_crystal", props -> new ItemCrystal(props, true));
    public static final DeferredItem<ItemCrystal> EMPOWERED_PALIS_CRYSTAL = ITEMS.registerItem("empowered_palis_crystal", props -> new ItemCrystal(props, true));
    public static final DeferredItem<ItemCrystal> EMPOWERED_DIAMATINE_CRYSTAL = ITEMS.registerItem("empowered_diamatine_crystal", props -> new ItemCrystal(props, true));
    public static final DeferredItem<ItemCrystal> EMPOWERED_VOID_CRYSTAL = ITEMS.registerItem("empowered_void_crystal", props -> new ItemCrystal(props, true));
    public static final DeferredItem<ItemCrystal> EMPOWERED_EMERADIC_CRYSTAL = ITEMS.registerItem("empowered_emeradic_crystal", props -> new ItemCrystal(props, true));
    public static final DeferredItem<ItemCrystal> EMPOWERED_ENORI_CRYSTAL = ITEMS.registerItem("empowered_enori_crystal", props -> new ItemCrystal(props, true));

    // BLACK QUARTZ
    public static final DeferredItem<ItemBase> BLACK_QUARTZ = ITEMS.registerItem("black_quartz", ItemBase::new);

    public static final DeferredItem<ItemEngineerGoggles> ENGINEERS_GOGGLES_ADVANCED = ITEMS.registerItem("engineers_goggles_advanced", props -> new ItemEngineerGoggles(props, true));
    public static final DeferredItem<ItemEngineerGoggles> ENGINEERS_GOGGLES = ITEMS.registerItem("engineers_goggles", props -> new ItemEngineerGoggles(props, false));
    public static final DeferredItem<ItemLaserRelayUpgrade> LASER_UPGRADE_RANGE = ITEMS.registerItem("laser_upgrade_range", ItemLaserRelayUpgrade::new);
    public static final DeferredItem<ItemLaserRelayUpgrade> LASER_UPGRADE_INVISIBILITY = ITEMS.registerItem("laser_upgrade_invisibility", ItemLaserRelayUpgrade::new);
    public static final DeferredItem<Filler> HANDHELD_FILLER = ITEMS.registerItem("handheld_filler", Filler::new);
    public static final DeferredItem<Sack> TRAVELERS_SACK = ITEMS.registerItem("travelers_sack", props -> new Sack(props, false));
    public static final DeferredItem<Sack> VOID_SACK = ITEMS.registerItem("void_sack", props -> new Sack(props, true));
    public static final DeferredItem<Worm> WORM = ITEMS.registerItem("worm", Worm::new);
    public static final DeferredItem<ItemPlayerProbe> PLAYER_PROBE = ITEMS.registerItem("player_probe", ItemPlayerProbe::new);
    public static final DeferredItem<ItemFilter> FILTER = ITEMS.registerItem("filter", ItemFilter::new);
    public static final DeferredItem<Item> ITEM_TAG = ITEMS.registerItem("item_tag", ItemTag::new);
    public static final DeferredItem<ItemWaterBowl> WATER_BOWL = ITEMS.registerItem("water_bowl", ItemWaterBowl::new);
    public static final DeferredItem<ItemGeneric> CRATE_KEEPER = ITEMS.registerItem("crate_keeper", props -> new ItemGeneric(props.stacksTo(1)));
    public static final DeferredItem<ItemLens> LENS_OF_COLOR = ITEMS.registerItem("lens_of_color", props -> new ItemLens(props, ActuallyAdditionsAPI.lensColor));
    public static final DeferredItem<ItemLens> LENS_OF_DETONATION = ITEMS.registerItem("lens_of_detonation", props -> new ItemLens(props, ActuallyAdditionsAPI.lensDetonation));
    public static final DeferredItem<ItemLens> LENS_OF_CERTAIN_DEATH = ITEMS.registerItem("lens_of_certain_death", props -> new ItemLens(props, ActuallyAdditionsAPI.lensDeath));
    public static final DeferredItem<ItemLens> LENS_OF_THE_KILLER = ITEMS.registerItem("lens_of_the_killer", props -> new ItemLens(props, ActuallyAdditionsAPI.lensEvenMoarDeath));
    public static final DeferredItem<ItemLens> LENS_OF_DISENCHANTING = ITEMS.registerItem("lens_of_disenchanting", props -> new ItemLens(props, ActuallyAdditionsAPI.lensDisenchanting));
    public static final DeferredItem<ItemLens> LENS_OF_THE_MINER = ITEMS.registerItem("lens_of_the_miner", props -> new ItemLens(props, ActuallyAdditionsAPI.lensMining));
    public static final DeferredItem<ItemLaserWrench> LASER_WRENCH = ITEMS.registerItem("laser_wrench", ItemLaserWrench::new);
    //    public static final DeferredItem<Item> itemChestToCrateUpgrade = ITEMS.register("", new ItemChestToCrateUpgrade("chest_to_crate_upgrade", TileEntityChest.class, InitBlocks.blockGiantChest.getDefaultState()));
    //    public static final DeferredItem<Item> itemSmallToMediumCrateUpgrade = ITEMS.register("", new ItemChestToCrateUpgrade("small_to_medium_crate_upgrade", TileEntityGiantChest.class, InitBlocks.blockGiantChestMedium.getDefaultState()));
    //    public static final DeferredItem<Item> itemMediumToLargeCrateUpgrade = ITEMS.register("", new ItemChestToCrateUpgrade("medium_to_large_crate_upgrade", TileEntityGiantChestMedium.class, InitBlocks.blockGiantChestLarge.getDefaultState()));
    public static final DeferredItem<ItemBooklet> ITEM_BOOKLET = ITEMS.registerItem("booklet", ItemBooklet::new);
    public static final DeferredItem<ItemGrowthRing> RING_OF_GROWTH = ITEMS.registerItem("ring_of_growth", ItemGrowthRing::new);
    public static final DeferredItem<ItemMagnetRing> RING_OF_MAGNETIZING = ITEMS.registerItem("ring_of_magnetizing", ItemMagnetRing::new);
    public static final DeferredItem<ItemTeleportStaff> TELEPORT_STAFF = ITEMS.registerItem("teleport_staff", ItemTeleportStaff::new);
    public static final DeferredItem<ItemWingsOfTheBats> WINGS_OF_THE_BATS = ITEMS.registerItem("wings_of_the_bats", ItemWingsOfTheBats::new);

    public static final DeferredItem<DrillItem> DRILL_MAIN = ITEMS.registerItem("drill_light_blue", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_BLACK = ITEMS.registerItem("drill_black", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_BLUE = ITEMS.registerItem("drill_blue", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_BROWN = ITEMS.registerItem("drill_brown", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_CYAN = ITEMS.registerItem("drill_cyan", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_GRAY = ITEMS.registerItem("drill_gray", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_GREEN = ITEMS.registerItem("drill_green", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_LIGHT_GRAY = ITEMS.registerItem("drill_light_gray", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_LIME = ITEMS.registerItem("drill_lime", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_MAGENTA = ITEMS.registerItem("drill_magenta", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_ORANGE = ITEMS.registerItem("drill_orange", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_PINK = ITEMS.registerItem("drill_pink", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_PURPLE = ITEMS.registerItem("drill_purple", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_RED = ITEMS.registerItem("drill_red", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_WHITE = ITEMS.registerItem("drill_white", DrillItem::new);
    public static final DeferredItem<DrillItem> DRILL_YELLOW = ITEMS.registerItem("drill_yellow", DrillItem::new);


    public static final DeferredItem<ItemBattery> SINGLE_BATTERY = ITEMS.registerItem("single_battery", props -> new ItemBattery(props, 200000, 1000));
    public static final DeferredItem<ItemBattery> DOUBLE_BATTERY = ITEMS.registerItem("double_battery", props -> new ItemBattery(props, 350000, 5000));
    public static final DeferredItem<ItemBattery> TRIPLE_BATTERY = ITEMS.registerItem("triple_battery", props -> new ItemBattery(props, 600000, 10000));
    public static final DeferredItem<ItemBattery> QUADRUPLE_BATTERY = ITEMS.registerItem("quadruple_battery", props -> new ItemBattery(props, 1000000, 30000));
    public static final DeferredItem<ItemBattery> QUINTUPLE_BATTERY = ITEMS.registerItem("quintuple_battery", props -> new ItemBattery(props, 2000000, 100000));
    public static final DeferredItem<ItemDrillUpgrade> DRILL_UPGRADE_SPEED = ITEMS.registerItem("drill_upgrade_speed", props -> new ItemDrillUpgrade(props, ItemDrillUpgrade.UpgradeType.SPEED));
    public static final DeferredItem<ItemDrillUpgrade> DRILL_UPGRADE_SPEED_II = ITEMS.registerItem("drill_upgrade_speed_ii", props -> new ItemDrillUpgrade(props, ItemDrillUpgrade.UpgradeType.SPEED_II));
    public static final DeferredItem<ItemDrillUpgrade> DRILL_UPGRADE_SPEED_III = ITEMS.registerItem("drill_upgrade_speed_iii", props -> new ItemDrillUpgrade(props, ItemDrillUpgrade.UpgradeType.SPEED_III));
    public static final DeferredItem<ItemDrillUpgrade> DRILL_UPGRADE_SILK_TOUCH = ITEMS.registerItem("drill_upgrade_silk_touch", props -> new ItemDrillUpgrade(props, ItemDrillUpgrade.UpgradeType.SILK_TOUCH));
    public static final DeferredItem<ItemDrillUpgrade> DRILL_UPGRADE_FORTUNE = ITEMS.registerItem("drill_upgrade_fortune", props -> new ItemDrillUpgrade(props, ItemDrillUpgrade.UpgradeType.FORTUNE));
    public static final DeferredItem<ItemDrillUpgrade> DRILL_UPGRADE_FORTUNE_II = ITEMS.registerItem("drill_upgrade_fortune_ii", props -> new ItemDrillUpgrade(props, ItemDrillUpgrade.UpgradeType.FORTUNE_II));
    public static final DeferredItem<ItemDrillUpgrade> DRILL_UPGRADE_THREE_BY_THREE = ITEMS.registerItem("drill_upgrade_three_by_three", props -> new ItemDrillUpgrade(props, ItemDrillUpgrade.UpgradeType.THREE_BY_THREE));
    public static final DeferredItem<ItemDrillUpgrade> DRILL_UPGRADE_FIVE_BY_FIVE = ITEMS.registerItem("drill_upgrade_five_by_five", props -> new ItemDrillUpgrade(props, ItemDrillUpgrade.UpgradeType.FIVE_BY_FIVE));
    public static final DeferredItem<ItemDrillUpgrade> DRILL_UPGRADE_BLOCK_PLACING = ITEMS.registerItem("drill_upgrade_block_placing", props -> new ItemDrillUpgrade(props, ItemDrillUpgrade.UpgradeType.PLACER));
    public static final DeferredItem<ItemPhantomConnector> PHANTOM_CONNECTOR = ITEMS.registerItem("phantom_connector", ItemPhantomConnector::new);
    //public static final DeferredItem<Item> FOOD = ITEMS.register("food", () -> new ItemBase()); //just... food? //TODO
    public static final DeferredItem<ItemCrafterOnAStick> CRAFTER_ON_A_STICK = ITEMS.registerItem("crafter_on_a_stick", ItemCrafterOnAStick::new);
    //public static final DeferredItem<Item> DUST = ITEMS.register("dust", ItemDust::new); //TODO flatten
    public static final DeferredItem<ItemSolidifiedExperience> SOLIDIFIED_EXPERIENCE = ITEMS.registerItem("solidified_experience", ItemSolidifiedExperience::new);
    public static final DeferredItem<ItemLeafBlower> LEAF_BLOWER = ITEMS.registerItem("leaf_blower", props -> new ItemLeafBlower(props, false));
    public static final DeferredItem<ItemLeafBlower> ADVANCED_LEAF_BLOWER = ITEMS.registerItem("advanced_leaf_blower", props -> new ItemLeafBlower(props, true));

    public static final DeferredItem<AABlockItem.AASeedItem> COFFEE_BEANS = ITEMS.registerItem("coffee_beans", props -> new AABlockItem.AASeedItem(ActuallyBlocks.COFFEE.get(), props));

    public static final DeferredItem<AABlockItem.AASeedItem> RICE_SEEDS = ITEMS.registerItem("rice_seeds", props -> new AABlockItem.AASeedItem(ActuallyBlocks.RICE.get(), props)); //() -> new ItemSeed("seedRice", ActuallyBlocks.RICE.get(), FOOD.get(), TheFoods.RICE.ordinal()));
    public static final DeferredItem<AABlockItem.AASeedItem> CANOLA_SEEDS = ITEMS.registerItem("canola_seeds", props -> new AABlockItem.AASeedItem(ActuallyBlocks.CANOLA.get(), props)); //() -> new ItemFoodSeed("seedCanola", ActuallyBlocks.CANOLA, itemMisc, 0, 1, 0.01F, 10).setPotionEffect(new PotionEffect(MobEffects.NAUSEA, 1000, 0), 0.2F));
    public static final DeferredItem<AABlockItem.AASeedItem> FLAX_SEEDS = ITEMS.registerItem("flax_seeds", props -> new AABlockItem.AASeedItem(ActuallyBlocks.FLAX.get(), props)); //() -> new ItemSeed("seedFlax", ActuallyBlocks.FLAX, Items.STRING, 0));

    // TOOLS & ARMOR
    public static final DeferredItem<AllInOneTool> WOODEN_AIOT = ITEMS.registerItem("wooden_aiot", props -> new AllInOneTool(props, ToolMaterial.WOOD));
    public static final DeferredItem<AllInOneTool> STONE_AIOT = ITEMS.registerItem("stone_aiot", props -> new AllInOneTool(props, ToolMaterial.STONE));
    public static final DeferredItem<AllInOneTool> IRON_AIOT = ITEMS.registerItem("iron_aiot", props -> new AllInOneTool(props, ToolMaterial.IRON));
    public static final DeferredItem<AllInOneTool> GOLD_AIOT = ITEMS.registerItem("gold_aiot", props -> new AllInOneTool(props, ToolMaterial.GOLD));
    public static final DeferredItem<AllInOneTool> DIAMOND_AIOT = ITEMS.registerItem("diamond_aiot", props -> new AllInOneTool(props, ToolMaterial.DIAMOND));
    public static final DeferredItem<AllInOneTool> NETHERITE_AIOT = ITEMS.registerItem("netherite_aiot", props -> new AllInOneTool(props, ToolMaterial.NETHERITE));

    // Banner Pattern
    public static final DeferredItem<Item> DRILL_PATTERN = ITEMS.registerItem("drill_pattern", props -> new Item(props.stacksTo(1).delayedComponent(DataComponents.PROVIDES_BANNER_PATTERNS, context -> context.getOrThrow(ActuallyTags.BannerPatterns.PATTERN_DRILL))));
    public static final DeferredItem<Item> LEAF_BLO_PATTERN = ITEMS.registerItem("leaf_blo_pattern", props -> new Item(props.stacksTo(1).delayedComponent(DataComponents.PROVIDES_BANNER_PATTERNS, context -> context.getOrThrow(ActuallyTags.BannerPatterns.PATTERN_LEAF_BLO))));
    public static final DeferredItem<Item> PHAN_CON_PATTERN = ITEMS.registerItem("phan_con_pattern", props -> new Item(props.stacksTo(1).delayedComponent(DataComponents.PROVIDES_BANNER_PATTERNS, context -> context.getOrThrow(ActuallyTags.BannerPatterns.PATTERN_PHAN_CON))));
    public static final DeferredItem<Item> BOOK_PATTERN = ITEMS.registerItem("book_pattern", props -> new Item(props.stacksTo(1).delayedComponent(DataComponents.PROVIDES_BANNER_PATTERNS, context -> context.getOrThrow(ActuallyTags.BannerPatterns.PATTERN_BOOK))));

    public static final Set<DeferredItem<? extends Item>> SIMPLE_ITEMS = ImmutableSet.of(
        // Crystals
        BLACK_QUARTZ, RESTONIA_CRYSTAL, PALIS_CRYSTAL, DIAMATINE_CRYSTAL,
        VOID_CRYSTAL, EMERADIC_CRYSTAL, ENORI_CRYSTAL, EMPOWERED_RESTONIA_CRYSTAL,
        EMPOWERED_PALIS_CRYSTAL, EMPOWERED_DIAMATINE_CRYSTAL, EMPOWERED_VOID_CRYSTAL, EMPOWERED_EMERADIC_CRYSTAL,
        EMPOWERED_ENORI_CRYSTAL,

        // The rest?
        RESTONIA_CRYSTAL_SHARD, PALIS_CRYSTAL_SHARD, DIAMATINE_CRYSTAL_SHARD, VOID_CRYSTAL_SHARD, EMERADIC_CRYSTAL_SHARD,
        ENORI_CRYSTAL_SHARD, ENGINEERS_GOGGLES, ENGINEERS_GOGGLES_ADVANCED, LASER_UPGRADE_RANGE, LASER_UPGRADE_INVISIBILITY,
        FILTER,
        RING, BASIC_COIL, ADVANCED_COIL, RICE_DOUGH, TINY_COAL, TINY_CHARCOAL, RICE_SLIMEBALL, CANOLA, EMPTY_CUP,
        BATS_WING, DRILL_CORE, LENS, ENDER_STAR, CRYSTALLIZED_CANOLA_SEED, EMPOWERED_CANOLA_SEED, LENS_OF_COLOR,
        LENS_OF_DETONATION, LENS_OF_CERTAIN_DEATH, LENS_OF_THE_KILLER, LENS_OF_DISENCHANTING, LENS_OF_THE_MINER,
        DRILL_UPGRADE_SPEED, DRILL_UPGRADE_SPEED_II, DRILL_UPGRADE_SPEED_III, DRILL_UPGRADE_SILK_TOUCH,
        DRILL_UPGRADE_FORTUNE, DRILL_UPGRADE_FORTUNE_II, DRILL_UPGRADE_THREE_BY_THREE, DRILL_UPGRADE_FIVE_BY_FIVE, DRILL_UPGRADE_BLOCK_PLACING,
        COFFEE_CUP, RICE,
/*        CRUSHED_IRON, CRUSHED_GOLD, CRUSHED_DIAMOND, CRUSHED_EMERALD, CRUSHED_LAPIS,
        CRUSHED_QUARTZ, CRUSHED_COAL, CRUSHED_BLACK_QUARTZ, */
        SOLIDIFIED_EXPERIENCE, ITEM_TAG,
        COFFEE_BEANS, RICE_SEEDS, CANOLA_SEEDS, FLAX_SEEDS, DRILL_PATTERN, LEAF_BLO_PATTERN, PHAN_CON_PATTERN, BOOK_PATTERN
    );

    public static final Set<DeferredItem<? extends Item>> TOOLS = ImmutableSet.of(
            // All in one tools
            WOODEN_AIOT, STONE_AIOT, IRON_AIOT, GOLD_AIOT, DIAMOND_AIOT, NETHERITE_AIOT,
            LEAF_BLOWER, ADVANCED_LEAF_BLOWER, CRAFTER_ON_A_STICK,
            RING_OF_GROWTH, RING_OF_MAGNETIZING, PHANTOM_CONNECTOR,
            LASER_WRENCH, TELEPORT_STAFF, WINGS_OF_THE_BATS, SINGLE_BATTERY, DOUBLE_BATTERY, TRIPLE_BATTERY, QUADRUPLE_BATTERY, QUINTUPLE_BATTERY,
            DRILL_BLACK, DRILL_BLUE, DRILL_BROWN, DRILL_CYAN, DRILL_GRAY, DRILL_GREEN, DRILL_MAIN, DRILL_LIGHT_GRAY,
            DRILL_LIME, DRILL_MAGENTA, DRILL_ORANGE, DRILL_PINK, DRILL_PURPLE, DRILL_RED, DRILL_WHITE, DRILL_YELLOW,
            HANDHELD_FILLER, TRAVELERS_SACK, VOID_SACK, PLAYER_PROBE, WATER_BOWL
            );

    private static Supplier<Item> basicItem() {
        return () -> new Item(defaultProps());
    }
    public static Item.Properties defaultProps() {
        return new Item.Properties();
    }

    public static Item.Properties defaultNonStacking() {
        return defaultProps().stacksTo(1);
    }

    public static void init(IEventBus evt) {
        ITEMS.register(evt);
        evt.addListener(ActuallyItems::registerCapabilities);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        for (DeferredHolder<Item, ? extends Item> holder : ITEMS.getEntries()) {
            if (holder.get() instanceof ItemEnergy energyItem) {
                event.registerItem(Capabilities.Energy.ITEM, (stack, access) -> energyItem.createEnergyHandler(access),
                        energyItem
                );
            }
        }
    }
}
