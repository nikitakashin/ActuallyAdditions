/*
 * This file ("InitBlocks.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.blocks;

import de.ellpeck.actuallyadditions.mod.ActuallyAdditions;
import de.ellpeck.actuallyadditions.mod.blocks.base.AACrops;
import de.ellpeck.actuallyadditions.mod.items.ActuallyItems;
import de.ellpeck.actuallyadditions.mod.items.metalists.Crystals;
import de.ellpeck.actuallyadditions.mod.tile.*;
import de.ellpeck.actuallyadditions.registration.AABlockReg;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public final class ActuallyBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ActuallyAdditions.MODID);
    public static final DeferredRegister<BlockEntityType<?>> TILES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, ActuallyAdditions.MODID);

    public static final Item.Properties defaultBlockItemProperties = new Item.Properties().stacksTo(64);

    // Casings
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> WOOD_CASING = new AABlockReg<>("wood_casing", ActuallyBlock::new, () -> miscBlockProperties().sound(SoundType.WOOD), AABlockItem::new);
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> IRON_CASING = new AABlockReg<>("iron_casing", ActuallyBlock::new, () -> miscBlockProperties().sound(SoundType.METAL), AABlockItem::new);
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> ENDER_CASING = new AABlockReg<>("ender_casing", ActuallyBlock::new, () -> miscBlockProperties().sound(SoundType.METAL), AABlockItem::new);
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> LAVA_FACTORY_CASING = new AABlockReg<>("lava_factory_casing", ActuallyBlock::new, () -> miscBlockProperties().sound(SoundType.METAL), AABlockItem::new);

    // Machines
    public static final AABlockReg<BlockFeeder, AABlockItem, TileEntityFeeder> FEEDER = new AABlockReg<>("feeder", BlockFeeder::new, () -> defaultPickProps(0.5F, 6.0F), AABlockItem::new, TileEntityFeeder::new);
    public static final AABlockReg<BlockCrusher, AABlockItem, TileEntityCrusher> CRUSHER = new AABlockReg<>("crusher", properties -> new BlockCrusher(properties, false),
        ActuallyBlocks::defaultPickProps, AABlockItem.BlockEntityEnergyItem::new, TileEntityCrusher::new);
    public static final AABlockReg<BlockCrusher, AABlockItem, TileEntityCrusher> CRUSHER_DOUBLE = new AABlockReg<>("crusher_double", properties -> new BlockCrusher(properties, true),
        ActuallyBlocks::defaultPickProps, AABlockItem.BlockEntityEnergyItem::new, TileEntityCrusherDouble::new);

    public static final AABlockReg<BlockEnergizer, AABlockItem, TileEntityEnergizer> ENERGIZER = new AABlockReg<>("energizer", properties -> new BlockEnergizer(properties, true),
        () -> defaultPickProps(2.0F, 10.0F), AABlockItem::new, TileEntityEnergizer::new);
    public static final AABlockReg<BlockEnergizer, AABlockItem, TileEntityEnervator> ENERVATOR = new AABlockReg<>("enervator", properties -> new BlockEnergizer(properties, false),
        () -> defaultPickProps(2.0F, 10.0F), AABlockItem::new, TileEntityEnervator::new);

    public static final AABlockReg<BlockLavaFactoryController, AABlockItem, TileEntityLavaFactoryController> LAVA_FACTORY_CONTROLLER
        = new AABlockReg<>("lava_factory_controller", BlockLavaFactoryController::new, () -> defaultPickProps(4.5F, 20.0F), AABlockItem::new, TileEntityLavaFactoryController::new);

    public static final AABlockReg<BlockLampController, AABlockItem, ?> LAMP_CONTROLLER = new AABlockReg<>("lamp_controller", BlockLampController::new, ActuallyBlocks::defaultPickProps, AABlockItem::new);

    public static final AABlockReg<BlockCanolaPress, AABlockItem, TileEntityCanolaPress> CANOLA_PRESS = new AABlockReg<>("canola_press", BlockCanolaPress::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityCanolaPress::new);

    public static final AABlockReg<BlockFermentingBarrel, AABlockItem, TileEntityFermentingBarrel> FERMENTING_BARREL = new AABlockReg<>("fermenting_barrel", BlockFermentingBarrel::new,
        BlockBehaviour.Properties::of, AABlockItem::new, TileEntityFermentingBarrel::new);

    public static final AABlockReg<BlockOilGenerator, AABlockItem, TileEntityOilGenerator> OIL_GENERATOR = new AABlockReg<>("oil_generator", BlockOilGenerator::new,
        ActuallyBlocks::defaultPickProps, AABlockItem.BlockEntityEnergyItem::new, TileEntityOilGenerator::new);

    public static final AABlockReg<BlockCoalGenerator, AABlockItem, TileEntityCoalGenerator> COAL_GENERATOR = new AABlockReg<>("coal_generator", BlockCoalGenerator::new,
        ActuallyBlocks::defaultPickProps, AABlockItem.BlockEntityEnergyItem::new, TileEntityCoalGenerator::new);

    public static final AABlockReg<BlockLeafGenerator, AABlockItem, TileEntityLeafGenerator> LEAF_GENERATOR = new AABlockReg<>("leaf_generator", BlockLeafGenerator::new,
        BlockBehaviour.Properties::of, AABlockItem.BlockEntityEnergyItem::new , TileEntityLeafGenerator::new);

    public static final AABlockReg<BlockXPSolidifier, AABlockItem, TileEntityXPSolidifier> XP_SOLIDIFIER = new AABlockReg<>("xp_solidifier", BlockXPSolidifier::new,
        () -> defaultPickProps(2.5F, 10.0F), AABlockItem::new, TileEntityXPSolidifier::new);

    public static final AABlockReg<BlockBreaker, AABlockItem, TileEntityBreaker> BREAKER = new AABlockReg<>("breaker", properties -> new BlockBreaker(properties, false),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityBreaker::new);
    public static final AABlockReg<BlockBreaker, AABlockItem, TileEntityPlacer> PLACER = new AABlockReg<>("placer", properties -> new BlockBreaker(properties, true),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityPlacer::new);
    public static final AABlockReg<BlockDropper, AABlockItem, TileEntityDropper> DROPPER = new AABlockReg<>("dropper", BlockDropper::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityDropper::new);
    public static final AABlockReg<BlockFluidCollector, AABlockItem, TileEntityFluidPlacer> FLUID_PLACER = new AABlockReg<>("fluid_placer", properties -> new BlockFluidCollector(properties, true),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityFluidPlacer::new);
    public static final AABlockReg<BlockFluidCollector, AABlockItem, TileEntityFluidCollector> FLUID_COLLECTOR = new AABlockReg<>("fluid_collector", properties -> new BlockFluidCollector(properties, false),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityFluidCollector::new);

    public static final AABlockReg<BlockFarmer, AABlockItem, TileEntityFarmer> FARMER = new AABlockReg<>("farmer", BlockFarmer::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityFarmer::new);

    public static final AABlockReg<BlockBioReactor, AABlockItem, TileEntityBioReactor> BIOREACTOR = new AABlockReg<>("bio_reactor", BlockBioReactor::new,
        () -> defaultPickProps(2.0F, 10.0F), AABlockItem::new, TileEntityBioReactor::new);

    public static final AABlockReg<BlockVerticalDigger, AABlockItem, TileEntityVerticalDigger> VERTICAL_DIGGER = new AABlockReg<>("vertical_digger", BlockVerticalDigger::new,
        () -> defaultPickProps(8F, 30F), AABlockItem::new, TileEntityVerticalDigger::new);

    public static final AABlockReg<BlockAtomicReconstructor, AABlockItem, TileEntityAtomicReconstructor> ATOMIC_RECONSTRUCTOR = new AABlockReg<>("atomic_reconstructor", BlockAtomicReconstructor::new,
            () -> defaultPickProps(10.0F, 80F), BlockAtomicReconstructor.TheItemBlock::new, TileEntityAtomicReconstructor::new);
    public static final AABlockReg<BlockRangedCollector, AABlockItem, TileEntityRangedCollector> RANGED_COLLECTOR = new AABlockReg<>("ranged_collector", BlockRangedCollector::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityRangedCollector::new);
    public static final AABlockReg<BlockLongRangeBreaker, AABlockItem, TileEntityLongRangeBreaker> LONG_RANGE_BREAKER = new AABlockReg<>("long_range_breaker", BlockLongRangeBreaker::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityLongRangeBreaker::new);

    public static final AABlockReg<BlockCoffeeMachine, AABlockItem, TileEntityCoffeeMachine> COFFEE_MACHINE = new AABlockReg<>("coffee_machine", BlockCoffeeMachine::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityCoffeeMachine::new);
    public static final AABlockReg<BlockPoweredFurnace, AABlockItem, TileEntityPoweredFurnace> POWERED_FURNACE = new AABlockReg<>("powered_furnace", BlockPoweredFurnace::new,
        ActuallyBlocks::defaultPickProps, AABlockItem.BlockEntityEnergyItem::new, TileEntityPoweredFurnace::new);

/*
    public static final AABlockReg<Crate, AABlockItem, CrateBE> CRATE_SMALL = new AABlockReg<>("crate_small", () -> new Crate(Crate.Size.SMALL),
        (b) -> new AABlockItem(b, defaultBlockItemProperties), (pos, state) -> new CrateBE(pos, state, Crate.Size.SMALL)); //TODO
*/


    // Crystal Blocks
    public static final AABlockReg<BlockCrystal, AABlockItem,?> ENORI_CRYSTAL = new AABlockReg<>("enori_crystal_block", properties -> new BlockCrystal(properties, false), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    public static final AABlockReg<BlockCrystal, AABlockItem,?> RESTONIA_CRYSTAL = new AABlockReg<>("restonia_crystal_block", properties -> new BlockCrystal(properties, false), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    public static final AABlockReg<BlockCrystal, AABlockItem,?> PALIS_CRYSTAL = new AABlockReg<>("palis_crystal_block", properties -> new BlockCrystal(properties, false), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    public static final AABlockReg<BlockCrystal, AABlockItem,?> DIAMATINE_CRYSTAL = new AABlockReg<>("diamatine_crystal_block", properties -> new BlockCrystal(properties, false), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    public static final AABlockReg<BlockCrystal, AABlockItem,?> VOID_CRYSTAL = new AABlockReg<>("void_crystal_block", properties -> new BlockCrystal(properties, false), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    public static final AABlockReg<BlockCrystal, AABlockItem,?> EMERADIC_CRYSTAL = new AABlockReg<>("emeradic_crystal_block", properties -> new BlockCrystal(properties, false), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    // Empowered Crystal Blocks
    public static final AABlockReg<BlockCrystal, AABlockItem,?> EMPOWERED_ENORI_CRYSTAL = new AABlockReg<>("empowered_enori_crystal_block", properties -> new BlockCrystal(properties, true), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    public static final AABlockReg<BlockCrystal, AABlockItem,?> EMPOWERED_RESTONIA_CRYSTAL = new AABlockReg<>("empowered_restonia_crystal_block", properties -> new BlockCrystal(properties, true), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    public static final AABlockReg<BlockCrystal, AABlockItem,?> EMPOWERED_PALIS_CRYSTAL = new AABlockReg<>("empowered_palis_crystal_block", properties -> new BlockCrystal(properties, true), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    public static final AABlockReg<BlockCrystal, AABlockItem,?> EMPOWERED_DIAMATINE_CRYSTAL = new AABlockReg<>("empowered_diamatine_crystal_block", properties -> new BlockCrystal(properties, true), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    public static final AABlockReg<BlockCrystal, AABlockItem,?> EMPOWERED_VOID_CRYSTAL = new AABlockReg<>("empowered_void_crystal_block", properties -> new BlockCrystal(properties, true), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    public static final AABlockReg<BlockCrystal, AABlockItem,?> EMPOWERED_EMERADIC_CRYSTAL = new AABlockReg<>("empowered_emeradic_crystal_block", properties -> new BlockCrystal(properties, true), ActuallyBlocks::defaultPickProps, BlockCrystal::createBlockItem);
    // Crystal Clusters
    public static final AABlockReg<CrystalClusterBlock, AABlockItem, ?> ENORI_CRYSTAL_CLUSTER = new AABlockReg<>("enori_crystal_cluster", properties -> new CrystalClusterBlock(properties, Crystals.IRON), BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<CrystalClusterBlock, AABlockItem, ?> RESTONIA_CRYSTAL_CLUSTER = new AABlockReg<>("restonia_crystal_cluster", properties -> new CrystalClusterBlock(properties, Crystals.REDSTONE), BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<CrystalClusterBlock, AABlockItem, ?> PALIS_CRYSTAL_CLUSTER = new AABlockReg<>("palis_crystal_cluster", properties -> new CrystalClusterBlock(properties, Crystals.LAPIS), BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<CrystalClusterBlock, AABlockItem, ?> DIAMATINE_CRYSTAL_CLUSTER = new AABlockReg<>("diamatine_crystal_cluster", properties -> new CrystalClusterBlock(properties, Crystals.DIAMOND), BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<CrystalClusterBlock, AABlockItem, ?> VOID_CRYSTAL_CLUSTER = new AABlockReg<>("void_crystal_cluster", properties -> new CrystalClusterBlock(properties, Crystals.COAL), BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<CrystalClusterBlock, AABlockItem, ?> EMERADIC_CRYSTAL_CLUSTER = new AABlockReg<>("emeradic_crystal_cluster", properties -> new CrystalClusterBlock(properties, Crystals.EMERALD), BlockBehaviour.Properties::of, AABlockItem::new);

    // LAMPS! SO MANY LAMPS
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_WHITE = new AABlockReg<>("lamp_white", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_ORANGE = new AABlockReg<>("lamp_orange", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_MAGENTA = new AABlockReg<>("lamp_magenta", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_LIGHT_BLUE = new AABlockReg<>("lamp_light_blue", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_YELLOW = new AABlockReg<>("lamp_yellow", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_LIME = new AABlockReg<>("lamp_lime", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_PINK = new AABlockReg<>("lamp_pink", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_GRAY = new AABlockReg<>("lamp_gray", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_LIGHT_GRAY = new AABlockReg<>("lamp_light_gray", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_CYAN = new AABlockReg<>("lamp_cyan", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_PURPLE = new AABlockReg<>("lamp_purple", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_BLUE = new AABlockReg<>("lamp_blue", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_BROWN = new AABlockReg<>("lamp_brown", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_GREEN = new AABlockReg<>("lamp_green", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_RED = new AABlockReg<>("lamp_red", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);
    public static final AABlockReg<BlockColoredLamp, AABlockItem, ?> LAMP_BLACK = new AABlockReg<>("lamp_black", BlockColoredLamp::new, BlockBehaviour.Properties::of, AABlockItem::new);

    // Empowerer / Display Stands
    public static final AABlockReg<BlockDisplayStand, AABlockItem, TileEntityEmpowerer> EMPOWERER = new AABlockReg<>("empowerer", properties -> new BlockDisplayStand(properties, true),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityEmpowerer::new);
    public static final AABlockReg<BlockDisplayStand, AABlockItem, TileEntityDisplayStand> DISPLAY_STAND = new AABlockReg<>("display_stand", properties -> new BlockDisplayStand(properties, false),
        ActuallyBlocks::defaultPickProps, AABlockItem.BlockEntityEnergyItem::new, TileEntityDisplayStand::new);

    // Interface Blocks
    public static final AABlockReg<BlockPlayerInterface, AABlockItem, TileEntityPlayerInterface> PLAYER_INTERFACE = new AABlockReg<>("player_interface", BlockPlayerInterface::new,
        () -> defaultPickProps(4.5F, 10.0F), AABlockItem::new, TileEntityPlayerInterface::new);
    public static final AABlockReg<BlockItemInterface, AABlockItem, TileEntityItemInterface> ITEM_INTERFACE = new AABlockReg<>("item_interface", BlockItemInterface::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityItemInterface::new);
    public static final AABlockReg<BlockItemInterfaceHopping, AABlockItem, TileEntityItemInterfaceHopping> ITEM_INTERFACE_HOPPING = new AABlockReg<>("hopping_item_interface", BlockItemInterfaceHopping::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityItemInterfaceHopping::new);

    // Phantom stuff
    public static final AABlockReg<BlockPhantom, AABlockItem, TileEntityPhantomItemface> PHANTOM_ITEMFACE = new AABlockReg<>("phantom_itemface", properties -> new BlockPhantom(properties, BlockPhantom.Type.ITEMFACE),
        () -> defaultPickProps(4.5F, 10.0F), AABlockItem::new, TileEntityPhantomItemface::new);
    public static final AABlockReg<BlockPhantom, AABlockItem, TileEntityPhantomPlacer> PHANTOM_PLACER = new AABlockReg<>("phantom_placer", properties -> new BlockPhantom(properties, BlockPhantom.Type.PLACER),
        () -> defaultPickProps(4.5F, 10.0F), AABlockItem::new, TileEntityPhantomPlacer::new);
    public static final AABlockReg<BlockPhantom, AABlockItem, TileEntityPhantomLiquiface> PHANTOM_LIQUIFACE = new AABlockReg<>("phantom_liquiface", properties -> new BlockPhantom(properties, BlockPhantom.Type.LIQUIFACE),
        () -> defaultPickProps(4.5F, 10.0F), AABlockItem::new, TileEntityPhantomLiquiface::new);
    public static final AABlockReg<BlockPhantom, AABlockItem, TileEntityPhantomEnergyface> PHANTOM_ENERGYFACE = new AABlockReg<>("phantom_energyface", properties -> new BlockPhantom(properties, BlockPhantom.Type.ENERGYFACE),
        () -> defaultPickProps(4.5F, 10.0F), AABlockItem::new, TileEntityPhantomEnergyface::new);
    public static final AABlockReg<BlockPhantom, AABlockItem, TileEntityPhantomRedstoneface> PHANTOM_REDSTONEFACE = new AABlockReg<>("phantom_redstoneface", properties -> new BlockPhantom(properties, BlockPhantom.Type.REDSTONEFACE),
        () -> defaultPickProps(4.5F, 10.0F), AABlockItem::new, TileEntityPhantomRedstoneface::new);
    public static final AABlockReg<BlockPhantom, AABlockItem, TileEntityPhantomBreaker> PHANTOM_BREAKER = new AABlockReg<>("phantom_breaker", properties -> new BlockPhantom(properties, BlockPhantom.Type.BREAKER),
        () -> defaultPickProps(4.5F, 10.0F), AABlockItem::new, TileEntityPhantomBreaker::new);
    public static final AABlockReg<BlockPhantomBooster, AABlockItem, ?> PHANTOM_BOOSTER = new AABlockReg<>("phantom_booster", BlockPhantomBooster::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new);

    // Misc Tiles
    public static final AABlockReg<BlockBatteryBox, AABlockItem, TileEntityBatteryBox> BATTERY_BOX = new AABlockReg<>("battery_box", BlockBatteryBox::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityBatteryBox::new);

    public static final AABlockReg<BlockFireworkBox, AABlockItem, TileEntityFireworkBox> FIREWORK_BOX = new AABlockReg<>("firework_box", BlockFireworkBox::new,
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityFireworkBox::new);

    public static final AABlockReg<BlockShockSuppressor, AABlockItem, TileEntityShockSuppressor> SHOCK_SUPPRESSOR = new AABlockReg<>("shock_suppressor", BlockShockSuppressor::new,
        () -> defaultPickProps(20F, 2000.0F), AABlockItem::new, TileEntityShockSuppressor::new);
    public static final AABlockReg<BlockHeatCollector, AABlockItem, TileEntityHeatCollector> HEAT_COLLECTOR = new AABlockReg<>("heat_collector", BlockHeatCollector::new,
        () -> defaultPickProps(2.5F, 10.0F), AABlockItem::new, TileEntityHeatCollector::new);

    // Freakin-Lasers
    public static final AABlockReg<BlockLaserRelay, AABlockItem, TileEntityLaserRelayEnergy> LASER_RELAY = new AABlockReg<>("laser_relay", properties -> new BlockLaserRelay(properties, BlockLaserRelay.Type.ENERGY_BASIC),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityLaserRelayEnergy::new);
    public static final AABlockReg<BlockLaserRelay, AABlockItem, TileEntityLaserRelayEnergyAdvanced> LASER_RELAY_ADVANCED = new AABlockReg<>("laser_relay_advanced", properties -> new BlockLaserRelay(properties, BlockLaserRelay.Type.ENERGY_ADVANCED),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityLaserRelayEnergyAdvanced::new);
    public static final AABlockReg<BlockLaserRelay, AABlockItem,TileEntityLaserRelayEnergyExtreme> LASER_RELAY_EXTREME = new AABlockReg<>("laser_relay_extreme", properties -> new BlockLaserRelay(properties, BlockLaserRelay.Type.ENERGY_EXTREME),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityLaserRelayEnergyExtreme::new);
    public static final AABlockReg<BlockLaserRelay, AABlockItem,TileEntityLaserRelayFluids> LASER_RELAY_FLUIDS = new AABlockReg<>("laser_relay_fluids", properties -> new BlockLaserRelay(properties, BlockLaserRelay.Type.FLUIDS),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityLaserRelayFluids::new);
    public static final AABlockReg<BlockLaserRelay, AABlockItem,TileEntityLaserRelayItem> LASER_RELAY_ITEM = new AABlockReg<>("laser_relay_item", properties -> new BlockLaserRelay(properties, BlockLaserRelay.Type.ITEM),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityLaserRelayItem::new);
    public static final AABlockReg<BlockLaserRelay, AABlockItem, TileEntityLaserRelayItemAdvanced> LASER_RELAY_ITEM_ADVANCED = new AABlockReg<>("laser_relay_item_advanced", properties -> new BlockLaserRelay(properties, BlockLaserRelay.Type.ITEM_WHITELIST),
        ActuallyBlocks::defaultPickProps, AABlockItem::new, TileEntityLaserRelayItemAdvanced::new);



    // Misc building blocks
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> BLACK_QUARTZ_ORE = new AABlockReg<>("black_quartz_ore", ActuallyBlock::new, ActuallyBlocks::miscBlockProperties, AABlockItem::new);

    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> ETHETIC_GREEN_BLOCK = new AABlockReg<>("ethetic_green_block", ActuallyBlock::new, ActuallyBlocks::miscBlockProperties, AABlockItem::new);
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> ETHETIC_WHITE_BLOCK = new AABlockReg<>("ethetic_white_block", ActuallyBlock::new, ActuallyBlocks::miscBlockProperties, AABlockItem::new);

    //Black Quartz
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> BLACK_QUARTZ = new AABlockReg<>("black_quartz_block", ActuallyBlock::new, ActuallyBlocks::miscBlockProperties, AABlockItem::new);
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> BLACK_QUARTZ_PILLAR = new AABlockReg<>("black_quartz_pillar_block", ActuallyBlock::new, ActuallyBlocks::miscBlockProperties, AABlockItem::new);
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> CHISELED_BLACK_QUARTZ = new AABlockReg<>("chiseled_black_quartz_block", ActuallyBlock::new, ActuallyBlocks::miscBlockProperties, AABlockItem::new);
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> SMOOTH_BLACK_QUARTZ = new AABlockReg<>("smooth_black_quartz_block", ActuallyBlock::new, ActuallyBlocks::miscBlockProperties, AABlockItem::new);
    public static final AABlockReg<ActuallyBlock, AABlockItem, ?> BLACK_QUARTZ_BRICK = new AABlockReg<>("black_quartz_brick_block", ActuallyBlock::new, ActuallyBlocks::miscBlockProperties, AABlockItem::new);

    //Walls
    public static final AABlockReg<WallBlock, AABlockItem, ?> ETHETIC_GREEN_WALL = new AABlockReg<>("ethetic_green_wall", WallBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(ETHETIC_GREEN_BLOCK.get()), AABlockItem::new);
    public static final AABlockReg<WallBlock, AABlockItem, ?> ETHETIC_WHITE_WALL = new AABlockReg<>("ethetic_white_wall", WallBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(ETHETIC_WHITE_BLOCK.get()), AABlockItem::new);
    public static final AABlockReg<WallBlock, AABlockItem, ?> BLACK_QUARTZ_WALL = new AABlockReg<>("black_quartz_wall", WallBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(BLACK_QUARTZ.get()), AABlockItem::new);
    public static final AABlockReg<WallBlock, AABlockItem, ?> CHISELED_BLACK_QUARTZ_WALL = new AABlockReg<>("chiseled_black_quartz_wall", WallBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(CHISELED_BLACK_QUARTZ.get()), AABlockItem::new);
    public static final AABlockReg<WallBlock, AABlockItem, ?> SMOOTH_BLACK_QUARTZ_WALL = new AABlockReg<>("smooth_black_quartz_wall", WallBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(CHISELED_BLACK_QUARTZ.get()), AABlockItem::new);
    public static final AABlockReg<WallBlock, AABlockItem, ?> BLACK_QUARTZ_BRICK_WALL = new AABlockReg<>("black_quartz_brick_wall", WallBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(CHISELED_BLACK_QUARTZ.get()), AABlockItem::new);
    public static final AABlockReg<WallBlock, AABlockItem, ?> BLACK_QUARTZ_PILLAR_WALL = new AABlockReg<>("black_quartz_pillar_wall", WallBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(BLACK_QUARTZ_PILLAR.get()), AABlockItem::new);

    //Slabs
    public static final AABlockReg<SlabBlock, AABlockItem, ?> ETHETIC_GREEN_SLAB = new AABlockReg<>("ethetic_green_slab", SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(ETHETIC_GREEN_BLOCK.get()), AABlockItem::new);
    public static final AABlockReg<SlabBlock, AABlockItem, ?> ETHETIC_WHITE_SLAB = new AABlockReg<>("ethetic_white_slab", SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(ETHETIC_WHITE_BLOCK.get()), AABlockItem::new);
    public static final AABlockReg<SlabBlock, AABlockItem, ?> BLACK_QUARTZ_SLAB = new AABlockReg<>("black_quartz_slab", SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(BLACK_QUARTZ.get()), AABlockItem::new);
    public static final AABlockReg<SlabBlock, AABlockItem, ?> CHISELED_BLACK_QUARTZ_SLAB = new AABlockReg<>("chiseled_black_quartz_slab", SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(CHISELED_BLACK_QUARTZ.get()), AABlockItem::new);
    public static final AABlockReg<SlabBlock, AABlockItem, ?> BLACK_QUARTZ_PILLAR_SLAB = new AABlockReg<>("black_quartz_pillar_slab", SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(BLACK_QUARTZ_PILLAR.get()), AABlockItem::new);
    public static final AABlockReg<SlabBlock, AABlockItem, ?> SMOOTH_BLACK_QUARTZ_SLAB = new AABlockReg<>("smooth_black_quartz_slab", SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(BLACK_QUARTZ_PILLAR.get()), AABlockItem::new);
    public static final AABlockReg<SlabBlock, AABlockItem, ?> BLACK_QUARTZ_BRICK_SLAB = new AABlockReg<>("black_quartz_brick_slab", SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(BLACK_QUARTZ_PILLAR.get()), AABlockItem::new);


    //Stairs
    public static final AABlockReg<StairBlock, AABlockItem, ?> ETHETIC_GREEN_STAIRS = new AABlockReg<>("ethetic_green_stairs", properties -> new StairBlock(ETHETIC_GREEN_BLOCK.get().defaultBlockState(), properties), () -> BlockBehaviour.Properties.ofFullCopy(ETHETIC_GREEN_BLOCK.get()), AABlockItem::new);
    public static final AABlockReg<StairBlock, AABlockItem, ?> ETHETIC_WHITE_STAIRS = new AABlockReg<>("ethetic_white_stairs", properties -> new StairBlock(ETHETIC_WHITE_BLOCK.get().defaultBlockState(), properties), () -> BlockBehaviour.Properties.ofFullCopy(ETHETIC_WHITE_BLOCK.get()), AABlockItem::new);
    public static final AABlockReg<StairBlock, AABlockItem, ?> BLACK_QUARTZ_STAIR = new AABlockReg<>("black_quartz_stair", properties -> new StairBlock(BLACK_QUARTZ.get().defaultBlockState(), properties), () -> BlockBehaviour.Properties.ofFullCopy(BLACK_QUARTZ.get()), AABlockItem::new);
    public static final AABlockReg<StairBlock, AABlockItem, ?> CHISELED_BLACK_QUARTZ_STAIR = new AABlockReg<>("chiseled_black_quartz_stair", properties -> new StairBlock(CHISELED_BLACK_QUARTZ.get().defaultBlockState(), properties), () -> BlockBehaviour.Properties.ofFullCopy(CHISELED_BLACK_QUARTZ.get()), AABlockItem::new);
    public static final AABlockReg<StairBlock, AABlockItem, ?> BLACK_QUARTZ_PILLAR_STAIR = new AABlockReg<>("black_quartz_pillar_stair", properties -> new StairBlock(BLACK_QUARTZ_PILLAR.get().defaultBlockState(), properties), () -> BlockBehaviour.Properties.ofFullCopy(BLACK_QUARTZ_PILLAR.get()), AABlockItem::new);
    public static final AABlockReg<StairBlock, AABlockItem, ?> SMOOTH_BLACK_QUARTZ_STAIR = new AABlockReg<>("smooth_black_quartz_stair", properties -> new StairBlock(BLACK_QUARTZ_PILLAR.get().defaultBlockState(), properties), () -> BlockBehaviour.Properties.ofFullCopy(BLACK_QUARTZ_PILLAR.get()), AABlockItem::new);
    public static final AABlockReg<StairBlock, AABlockItem, ?> BLACK_QUARTZ_BRICK_STAIR = new AABlockReg<>("black_quartz_brick_stair", properties -> new StairBlock(BLACK_QUARTZ_PILLAR.get().defaultBlockState(), properties), () -> BlockBehaviour.Properties.ofFullCopy(BLACK_QUARTZ_PILLAR.get()), AABlockItem::new);




    // Other Misc Blocks
    public static final AABlockReg<BlockTinyTorch, AABlockItem, ?> TINY_TORCH = new AABlockReg<>("tiny_torch", BlockTinyTorch::new,
        BlockBehaviour.Properties::of, AABlockItem::new);


    public static Supplier<AACrops> CANOLA = BLOCKS.registerBlock("canola", properties -> new AACrops(properties, ActuallyItems.CANOLA_SEEDS), ActuallyBlocks::defaultCropProps);
    public static Supplier<AACrops> RICE = BLOCKS.registerBlock("rice", properties -> new AACrops(properties, ActuallyItems.RICE_SEEDS), ActuallyBlocks::defaultCropProps);
    public static Supplier<AACrops> FLAX = BLOCKS.registerBlock("flax", properties -> new AACrops(properties, ActuallyItems.FLAX_SEEDS), ActuallyBlocks::defaultCropProps);
    public static Supplier<AACrops> COFFEE = BLOCKS.registerBlock("coffee", properties -> new AACrops(properties, ActuallyItems.COFFEE_BEANS), ActuallyBlocks::defaultCropProps);

    public static final AABlockReg<BlockGreenhouseGlass, AABlockItem, ?> GREENHOUSE_GLASS = new AABlockReg<>("greenhouse_glass", BlockGreenhouseGlass::new,
        () -> defaultPickProps(0.5F, 10.0F), AABlockItem::new);

    public static BlockBehaviour.Properties miscBlockProperties() {
        return BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.5f, 10f);
    }

    public static BlockBehaviour.Properties defaultPickProps(float hardness, float resistance) {
        return BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(hardness, resistance).sound(SoundType.STONE);
    }

    public static BlockBehaviour.Properties defaultPickProps() {
        return BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.5F, 10.0F).sound(SoundType.STONE);
    }

    public static BlockBehaviour.Properties defaultCropProps() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).pushReaction(PushReaction.DESTROY).noCollision().randomTicks().instabreak().sound(SoundType.CROP);
    }

    public static void init(IEventBus evt) {
        BLOCKS.register(evt);
        TILES.register(evt);
        evt.addListener(ActuallyBlocks::registerCapabilities);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        List<BlockEntityType<? extends TileEntityBase>> types = List.of(
                FEEDER.getTileEntityType(),
                CRUSHER.getTileEntityType(),
                CRUSHER_DOUBLE.getTileEntityType(),
                ENERGIZER.getTileEntityType(),
                ENERVATOR.getTileEntityType(),
                LAVA_FACTORY_CONTROLLER.getTileEntityType(),
                CANOLA_PRESS.getTileEntityType(),
                FERMENTING_BARREL.getTileEntityType(),
                OIL_GENERATOR.getTileEntityType(),
                COAL_GENERATOR.getTileEntityType(),
                LEAF_GENERATOR.getTileEntityType(),
                XP_SOLIDIFIER.getTileEntityType(),
                BREAKER.getTileEntityType(),
                PLACER.getTileEntityType(),
                DROPPER.getTileEntityType(),
                FLUID_PLACER.getTileEntityType(),
                FLUID_COLLECTOR.getTileEntityType(),
                FARMER.getTileEntityType(),
                BIOREACTOR.getTileEntityType(),
                VERTICAL_DIGGER.getTileEntityType(),
                ATOMIC_RECONSTRUCTOR.getTileEntityType(),
                RANGED_COLLECTOR.getTileEntityType(),
                LONG_RANGE_BREAKER.getTileEntityType(),
                COFFEE_MACHINE.getTileEntityType(),
                POWERED_FURNACE.getTileEntityType(),
                EMPOWERER.getTileEntityType(),
                DISPLAY_STAND.getTileEntityType(),
                PLAYER_INTERFACE.getTileEntityType(),
                ITEM_INTERFACE.getTileEntityType(),
                ITEM_INTERFACE_HOPPING.getTileEntityType(),
                PHANTOM_ITEMFACE.getTileEntityType(),
                PHANTOM_PLACER.getTileEntityType(),
                PHANTOM_LIQUIFACE.getTileEntityType(),
                PHANTOM_ENERGYFACE.getTileEntityType(),
                PHANTOM_REDSTONEFACE.getTileEntityType(),
                PHANTOM_BREAKER.getTileEntityType(),
                BATTERY_BOX.getTileEntityType(),
                FIREWORK_BOX.getTileEntityType(),
                SHOCK_SUPPRESSOR.getTileEntityType(),
                HEAT_COLLECTOR.getTileEntityType(),
                LASER_RELAY.getTileEntityType(),
                LASER_RELAY_ADVANCED.getTileEntityType(),
                LASER_RELAY_EXTREME.getTileEntityType(),
                LASER_RELAY_FLUIDS.getTileEntityType(),
                LASER_RELAY_ITEM.getTileEntityType(),
                LASER_RELAY_ITEM_ADVANCED.getTileEntityType()
        );

        types.forEach(type -> {
            event.registerBlockEntity(Capabilities.Item.BLOCK, type, TileEntityBase::getItemResourceHandler);
            event.registerBlockEntity(Capabilities.Energy.BLOCK, type, TileEntityBase::getEnergyHandler);
            event.registerBlockEntity(Capabilities.Fluid.BLOCK, type, TileEntityBase::getFluidResourceHandler);
        });
    }
}
