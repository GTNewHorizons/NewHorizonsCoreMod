package com.dreammaster.scripts;

import static com.dreammaster.scripts.IngredientFactory.getModItem;
import static gregtech.api.enums.Materials.ElvenElementium;
import static gregtech.api.enums.Materials.Ichorium;
import static gregtech.api.enums.Mods.BloodMagic;
import static gregtech.api.enums.Mods.Botania;
import static gregtech.api.enums.Mods.BuildCraftFactory;
import static gregtech.api.enums.Mods.BuildCraftTransport;
import static gregtech.api.enums.Mods.ElectroMagicTools;
import static gregtech.api.enums.Mods.ForbiddenMagic;
import static gregtech.api.enums.Mods.HardcoreEnderExpansion;
import static gregtech.api.enums.Mods.IndustrialCraft2;
import static gregtech.api.enums.Mods.IronChests;
import static gregtech.api.enums.Mods.PamsHarvestCraft;
import static gregtech.api.enums.Mods.Railcraft;
import static gregtech.api.enums.Mods.RandomThings;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.ThaumicBoots;
import static gregtech.api.enums.Mods.ThaumicTinkerer;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.enums.Mods.TwilightForest;
import static gregtech.api.enums.Mods.UtilitiesInExcess;
import static gregtech.api.enums.Mods.WirelessRedstoneCBECore;
import static gregtech.api.enums.Mods.WirelessRedstoneCBELogic;
import static gregtech.api.enums.OrePrefixes.ring;
import static gregtech.api.enums.OrePrefixes.screw;
import static gregtech.api.recipe.RecipeMaps.alloySmelterRecipes;
import static gregtech.api.recipe.RecipeMaps.assemblerRecipes;
import static gregtech.api.recipe.RecipeMaps.extractorRecipes;
import static gregtech.api.util.GTRecipeBuilder.MINUTES;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static gregtech.api.util.GTRecipeBuilder.TICKS;

import java.util.Arrays;
import java.util.List;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;

import com.dreammaster.block.BlockList;
import com.dreammaster.thaumcraft.TCHelper;
import com.dreammaster.tinkersConstruct.TConstructHelper;
import com.fouristhenumber.utilitiesinexcess.api.EnderLocusRegistry;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.Mods;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.enums.TierEU;
import gregtech.api.util.GTOreDictUnificator;
import gtPlusPlus.xmod.gregtech.api.enums.GregtechItemList;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.crafting.InfusionRecipe;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.ResearchPage;
import thaumicboots.api.TB_Aspect;

public class ScriptUtilitiesInExcess implements IScriptLoader {

    @Override
    public String getScriptName() {
        return "Utilities In Excess";
    }

    @Override
    public List<Mods> getDependencies() {
        return Arrays.asList(
                BloodMagic,
                Botania,
                BuildCraftFactory,
                BuildCraftTransport,
                ElectroMagicTools,
                UtilitiesInExcess,
                ForbiddenMagic,
                HardcoreEnderExpansion,
                IndustrialCraft2,
                IronChests,
                PamsHarvestCraft,
                Railcraft,
                RandomThings,
                Thaumcraft,
                ThaumicBoots,
                ThaumicTinkerer,
                TinkerConstruct,
                TwilightForest,
                WirelessRedstoneCBECore,
                WirelessRedstoneCBELogic);
    }

    @Override
    public void loadRecipes() {

        // Diamond-Etched Computational Matrix
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 0),
                getModItem(UtilitiesInExcess.ID, "endspark", 1, 11),
                "plateDiamond",
                getModItem(UtilitiesInExcess.ID, "endspark", 1, 11),
                "plateTitanium",
                "circuitData",
                "plateTitanium",
                getModItem(UtilitiesInExcess.ID, "endspark", 1, 11),
                "plateDiamond",
                getModItem(UtilitiesInExcess.ID, "endspark", 1, 11));
        // Blackout Curtains
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "blackout_curtains", 1, 0),
                new ItemStack(Blocks.carpet, 1, 15),
                new ItemStack(Blocks.carpet, 1, 15),
                null,
                new ItemStack(Blocks.carpet, 1, 15),
                new ItemStack(Blocks.carpet, 1, 15),
                null,
                new ItemStack(Blocks.carpet, 1, 15),
                new ItemStack(Blocks.carpet, 1, 15),
                null);
        // Redstone Clock
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "redstone_clock", 1, 0),
                "plateRedAlloy",
                "gearWood",
                "plateRedAlloy",
                "gearWood",
                new ItemStack(Items.clock),
                "gearWood",
                "plateRedAlloy",
                "stickRedAlloy",
                "plateRedAlloy");
        // Void Quarry Upgrade: World Hole
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 0),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                getModItem(UtilitiesInExcess.ID, "compressed_cobblestone", 1, 4),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                getModItem(UtilitiesInExcess.ID, "compressed_dirt", 1, 5),
                "gearDiamond",
                getModItem(UtilitiesInExcess.ID, "compressed_dirt", 1, 5),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                getModItem(UtilitiesInExcess.ID, "compressed_cobblestone", 1, 4),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5));
        // Void Quarry Upgrade: Silk Touch
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 1),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                getModItem(TinkerConstruct.ID, "materials", 1, 26),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "plateTitanium",
                "gearDiamond",
                "plateTitanium",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                getModItem(TinkerConstruct.ID, "materials", 1, 26),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5));
        // Void Quarry Upgrade: Fortune 1
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 6),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "plateTitanium",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "plateTitanium",
                "gearDiamond",
                "plateTitanium",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "plateTitanium",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5));
        // Void Quarry Upgrade: Fortune 2
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 7),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "plateTungstenSteel",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "plateTungstenSteel",
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 6),
                "plateTungstenSteel",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "plateTungstenSteel",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5));
        // Void Quarry Upgrade: Fortune 3
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 8),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "plateChrome",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "plateChrome",
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 7),
                "plateChrome",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "plateChrome",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5));
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 3),
                ItemList.AcceleratorHV.get(1),
                "gearTitanium",
                ItemList.AcceleratorHV.get(1),
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "gearDiamond",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                ItemList.AcceleratorHV.get(1),
                "gearTitanium",
                ItemList.AcceleratorHV.get(1));
        // Void Quarry Upgrade: Speed 2
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 4),
                ItemList.AcceleratorEV.get(1),
                "gearTungstenSteel",
                ItemList.AcceleratorEV.get(1),
                "gearTungstenSteel",
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 3),
                "gearTungstenSteel",
                ItemList.AcceleratorEV.get(1),
                "gearTungstenSteel",
                ItemList.AcceleratorEV.get(1));
        // Void Quarry Upgrade: Speed 3
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 5),
                ItemList.AcceleratorIV.get(1),
                "gearChrome",
                ItemList.AcceleratorIV.get(1),
                "gearChrome",
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 4),
                "gearChrome",
                ItemList.AcceleratorIV.get(1),
                "gearChrome",
                ItemList.AcceleratorIV.get(1));
        // Void Quarry Upgrade: Fluid Pump
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "void_quarry_upgrade", 1, 2),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                getModItem(UtilitiesInExcess.ID, "smart_pump", 1, 0),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                "pipeLargeTungstenSteel",
                "pipeSmallStainlessSteel",
                "pipeLargeTungstenSteel",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                getModItem(UtilitiesInExcess.ID, "smart_pump", 1, 0),
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5));

        // Transfer Node Upgrades
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "plateRedAlloy",
                "plateDiamond",
                "plateRedAlloy",
                "plateDiamond",
                "gearStainlessSteel",
                "plateDiamond",
                "plateRedAlloy",
                "plateDiamond",
                "plateRedAlloy");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 1),
                "plateRedAlloy",
                Blocks.iron_bars,
                "plateRedAlloy",
                Blocks.iron_bars,
                "gearStainlessSteel",
                Blocks.iron_bars,
                "plateRedAlloy",
                Blocks.iron_bars,
                "plateRedAlloy");
        addShapelessRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 1),
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 1));
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 10),
                "plateLapis",
                BlockList.SteelBars.get(),
                "plateLapis",
                BlockList.SteelBars.get(),
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 1),
                BlockList.SteelBars.get(),
                "plateLapis",
                BlockList.SteelBars.get(),
                "plateLapis");
        addShapelessRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 10),
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 10));
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 2),
                "plateLapis",
                Items.diamond_pickaxe,
                "plateLapis",
                Items.iron_pickaxe,
                "gearDiamond",
                Items.iron_pickaxe,
                "plateLapis",
                Items.diamond_pickaxe,
                "plateLapis");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 5),
                "plateEnderEye",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 2),
                "plateEnderEye",
                "gearIridium",
                getModItem(WirelessRedstoneCBELogic.ID, "wirelessLogic", 1, 0),
                "gearIridium",
                "plateEnderEye",
                "plateNetherStar",
                "plateEnderEye");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 6),
                "plateEnderEye",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 2),
                "plateEnderEye",
                "gearIridium",
                getModItem(WirelessRedstoneCBECore.ID, "recieverDish", 1, 0),
                "gearIridium",
                "plateEnderEye",
                "plateNetherStar",
                "plateEnderEye");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 7),
                "plateRedAlloy",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "plateRedAlloy",
                "craftingToolWrench",
                "gearDiamond",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "plateRedAlloy",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "plateRedAlloy");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 8),
                "plateRedAlloy",
                "craftingToolWrench",
                "plateRedAlloy",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "gearDiamond",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "plateRedAlloy",
                null,
                "plateRedAlloy");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 8),
                "plateRedAlloy",
                null,
                "plateRedAlloy",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "gearDiamond",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "plateRedAlloy",
                "craftingToolWrench",
                "plateRedAlloy");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 9),
                "plateRedAlloy",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "plateRedAlloy",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "gearDiamond",
                "craftingToolWrench",
                "plateRedAlloy",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "plateRedAlloy");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 3),
                "plateRedAlloy",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "plateRedAlloy",
                "craftingToolWrench",
                "gearDiamond",
                ItemList.Electric_Piston_MV.get(1L),
                "plateRedAlloy",
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 0),
                "plateRedAlloy");

        // Paint Roller
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "paint_roller", 1, 0),
                null,
                getModItem(PamsHarvestCraft.ID, "wovencottonItem", 1, 0),
                getModItem(PamsHarvestCraft.ID, "wovencottonItem", 1, 0),
                null,
                "stickWood",
                getModItem(PamsHarvestCraft.ID, "wovencottonItem", 1, 0),
                "stickWood",
                null,
                null);
        // Drum
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "drum", 1, 0),
                "plateSteel",
                "ringMeteoricSteel",
                "plateSteel",
                "plateSteel",
                "pipeHugeSteel",
                "plateSteel",
                "plateSteel",
                "ringMeteoricSteel",
                "plateSteel");
        // Bedrockium Drum
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "bedrockium_drum", 1, 0),
                "plateBedrockium",
                "ringTungstenSteel",
                "plateBedrockium",
                "plateBedrockium",
                getModItem(UtilitiesInExcess.ID, "drum", 1, 0),
                "plateBedrockium",
                "plateBedrockium",
                "ringTungstenSteel",
                "plateBedrockium");
        // Conveyor
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "conveyor", 1, 0),
                "craftingToolHardHammer",
                new ItemStack(Blocks.rail),
                "craftingToolWrench",
                ItemList.Conveyor_Module_LV.get(1L),
                "frameGtSteel",
                ItemList.Conveyor_Module_LV.get(1L),
                "gearGtSmallSteel",
                ItemList.Electric_Motor_LV.get(1L),
                "gearGtSmallSteel");
        // Filing Cabinet
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "filing_cabinet", 1, 0),
                "plateSteel",
                "chestWood",
                "plateSteel",
                "screwSteel",
                getModItem(IronChests.ID, "BlockIronChest", 1, 0),
                "screwSteel",
                "plateSteel",
                "chestWood",
                "plateSteel");
        // Advanced Filing Cabinet
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "filing_cabinet", 1, 1),
                getModItem(UtilitiesInExcess.ID, "magic_wood", 1, 0),
                getModItem(UtilitiesInExcess.ID, "filing_cabinet", 1, 0),
                getModItem(UtilitiesInExcess.ID, "magic_wood", 1, 0),
                "screwSteel",
                getModItem(UtilitiesInExcess.ID, "filing_cabinet", 1, 0),
                "screwSteel",
                getModItem(UtilitiesInExcess.ID, "magic_wood", 1, 0),
                getModItem(UtilitiesInExcess.ID, "filing_cabinet", 1, 0),
                getModItem(UtilitiesInExcess.ID, "magic_wood", 1, 0));
        // TODO: recipe for elite cabinet and upgrade
        // Watering Can
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "watering_can_basic", 1, 0),
                "craftingToolHardHammer",
                "ringSteel",
                "craftingToolScrewdriver",
                "plateAnyIron",
                "plateAnyIron",
                "stickAnyIron",
                "plateAnyIron",
                "plateAnyIron",
                "screwSteel");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "watering_can_basic", 1, 0),
                "craftingToolScrewdriver",
                "ringSteel",
                "craftingToolHardHammer",
                "plateAnyIron",
                "plateAnyIron",
                "stickAnyIron",
                "plateAnyIron",
                "plateAnyIron",
                "screwSteel");
        GTValues.RA.stdBuilder()
                .itemInputs(
                        GTOreDictUnificator.get(OrePrefixes.plate, Materials.Iron, 4),
                        GTOreDictUnificator.get(OrePrefixes.stick, Materials.Iron, 1),
                        GTOreDictUnificator.get(OrePrefixes.ring, Materials.Steel, 1),
                        GTOreDictUnificator.get(OrePrefixes.screw, Materials.Steel, 1))
                .circuit(5).fluidInputs(Materials.Water.getFluid(1000))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "watering_can_basic", 1, 0)).duration(4 * SECONDS)
                .eut(TierEU.RECIPE_MV).addTo(assemblerRecipes);
        // Advanced Watering Can
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "watering_can_advanced", 1, 0),
                "craftingToolHardHammer",
                "ringAluminium",
                "craftingToolScrewdriver",
                "plateAluminium",
                "plateAluminium",
                "plateAluminium",
                "plateAluminium",
                "plateAluminium",
                "screwAluminium");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "watering_can_advanced", 1, 0),
                "craftingToolScrewdriver",
                "ringAluminium",
                "craftingToolHardHammer",
                "plateAluminium",
                "plateAluminium",
                "plateAluminium",
                "plateAluminium",
                "plateAluminium",
                "screwAluminium");
        // Elite Watering Can
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "watering_can_elite", 1, 0),
                "craftingToolHardHammer",
                "ringStainlessSteel",
                "craftingToolScrewdriver",
                "plateStainlessSteel",
                "plateStainlessSteel",
                "plateStainlessSteel",
                "plateStainlessSteel",
                "plateStainlessSteel",
                "screwStainlessSteel");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "watering_can_elite", 1, 0),
                "craftingToolScrewdriver",
                "ringStainlessSteel",
                "craftingToolHardHammer",
                "plateStainlessSteel",
                "plateStainlessSteel",
                "plateStainlessSteel",
                "plateStainlessSteel",
                "plateStainlessSteel",
                "screwStainlessSteel");
        // Sound Muffler
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "sound_muffler", 1, 0),
                "blockWool",
                "blockWool",
                "blockWool",
                "blockWool",
                new ItemStack(Blocks.noteblock),
                "blockWool",
                "blockWool",
                getModItem(UtilitiesInExcess.ID, "block_update_detector", 1, 0),
                "blockWool");
        // Rain Muffler
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "rain_muffler", 1, 1),
                "blockWool",
                getModItem(UtilitiesInExcess.ID, "sound_muffler", 1, 0),
                "blockWool",
                getModItem(UtilitiesInExcess.ID, "sound_muffler", 1, 0),
                new ItemStack(Items.water_bucket),
                getModItem(UtilitiesInExcess.ID, "sound_muffler", 1, 0),
                getModItem(UtilitiesInExcess.ID, "sound_muffler", 1, 0),
                getModItem(UtilitiesInExcess.ID, "block_update_detector", 1, 0),
                getModItem(UtilitiesInExcess.ID, "sound_muffler", 1, 0));

        // Transfer Pipe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                "foilSteel",
                "plateSteel",
                "foilSteel",
                "craftingToolWrench",
                "stickRedAlloy",
                "craftingToolHardHammer",
                "foilSteel",
                "plateSteel",
                "foilSteel");
        // Sorting Pipe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 3),
                "foilSteel",
                "circuitBasic",
                "foilSteel",
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                "craftingToolHardHammer",
                "foilSteel",
                "circuitBasic",
                "foilSteel");
        // Filter Pipe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 2),
                "foilSteel",
                "circuitGood",
                "foilSteel",
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                "craftingToolHardHammer",
                "foilSteel",
                "circuitGood",
                "foilSteel");
        // Rationing Pipe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 5),
                "foilSteel",
                "circuitAdvanced",
                "foilSteel",
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 3),
                "craftingToolHardHammer",
                "foilSteel",
                "circuitAdvanced",
                "foilSteel");
        // Hyper-Rationing Pipe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 6),
                "foilSteel",
                "circuitData",
                "foilSteel",
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 5),
                "craftingToolHardHammer",
                "foilSteel",
                "circuitData",
                "foilSteel");
        // Energy Pipe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 7),
                "foilRedAlloy",
                "plateRedAlloy",
                "foilRedAlloy",
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                "craftingToolHardHammer",
                "foilRedAlloy",
                "plateRedAlloy",
                "foilRedAlloy");
        // Crossover Pipe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 1),
                "craftingToolHardHammer",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                "screwSteel",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                "screwSteel",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                "craftingToolScrewdriver");
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 1),
                "craftingToolScrewdriver",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                "screwSteel",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                "screwSteel",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                "craftingToolHardHammer");
        // Mod Sorting Pipe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 4),
                "foilSteel",
                "circuitBasic",
                "foilSteel",
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 3),
                "craftingToolHardHammer",
                "foilSteel",
                "circuitBasic",
                "foilSteel");
        // Energy Extraction Pipe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 8),
                "foilElectrum",
                "plateElectrum",
                "foilElectrum",
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 7),
                "craftingToolHardHammer",
                "foilElectrum",
                "plateElectrum",
                "foilElectrum");
        // Retrieval Node (Items)
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "retrieval_node", 1, 0),
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, wildcard),
                "craftingToolHardHammer",
                "screwEnderPearl",
                ItemList.Conveyor_Module_LV.get(1L),
                "screwEnderPearl",
                getModItem(UtilitiesInExcess.ID, "transfer_node", 1, 0),
                getModItem(UtilitiesInExcess.ID, "transfer_node", 1, 0),
                getModItem(UtilitiesInExcess.ID, "transfer_node", 1, 0));
        // Retrieval Node (Fluid)
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "retrieval_node", 1, 1),
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, wildcard),
                "craftingToolHardHammer",
                "screwEnderPearl",
                ItemList.Electric_Pump_LV.get(1L),
                "screwEnderPearl",
                getModItem(UtilitiesInExcess.ID, "transfer_node", 1, 1),
                getModItem(UtilitiesInExcess.ID, "transfer_node", 1, 1),
                getModItem(UtilitiesInExcess.ID, "transfer_node", 1, 1));
        // Transfer Node (Items)
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_node", 1, 0),
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, wildcard),
                "craftingToolHardHammer",
                "screwEnderPearl",
                ItemList.Conveyor_Module_LV.get(1L),
                "screwEnderPearl",
                GTOreDictUnificator.get(OrePrefixes.gearGtSmall, Materials.Steel, 1L),
                "pipeMediumBrass",
                GTOreDictUnificator.get(OrePrefixes.gearGtSmall, Materials.Steel, 1L));
        // Transfer Node (Fluid)
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_node", 1, 1),
                "craftingToolWrench",
                getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, wildcard),
                "craftingToolHardHammer",
                "screwEnderPearl",
                ItemList.Electric_Pump_LV.get(1L),
                "screwEnderPearl",
                GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.Steel, 1L),
                ItemList.Electric_Pump_LV.get(1L),
                GTOreDictUnificator.get(OrePrefixes.pipeMedium, Materials.Steel, 1L));

        // Smooth Glass
        addShapelessRecipe(
                getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0),
                getModItem(TinkerConstruct.ID, "GlassBlock", 1, 0));
        // Significantly Shrunk Chest
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "significantly_shrunk_chest", 1, 0),
                "craftingToolHardHammer",
                GTOreDictUnificator.get(OrePrefixes.plate, Materials.Wood, 1L),
                "craftingToolSaw",
                GTOreDictUnificator.get(OrePrefixes.plate, Materials.Wood, 1L),
                "itemFlint",
                GTOreDictUnificator.get(OrePrefixes.plate, Materials.Wood, 1L),
                null,
                GTOreDictUnificator.get(OrePrefixes.plate, Materials.Wood, 1L),
                null);
        GTValues.RA.stdBuilder()
                .itemInputs(new ItemStack(Items.flint), GTOreDictUnificator.get(OrePrefixes.plate, Materials.Wood, 2L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "significantly_shrunk_chest", 1, 0))
                .duration(2 * SECONDS + 10 * TICKS).eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        // TODO: Radically reduced and marginally maximized chests
        // Collector
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "collector", 1, 0),
                "lensEnderPearl",
                "blockEnderObsidian",
                "lensEnderPearl",
                "craftingToolHardHammer",
                "blockEnderObsidian",
                "craftingToolWrench",
                "stoneObsidian",
                "stoneObsidian",
                "stoneObsidian");
        addShapelessRecipe(
                getModItem(UtilitiesInExcess.ID, "collector", 1, 0),
                getModItem(RandomThings.ID, "advancedItemCollector", 1, 0));
        // Ender Locus
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "ender_locus", 1, 0),
                "plateEnderEye",
                getModItem(HardcoreEnderExpansion.ID, "altar_nexus", 1, 0),
                "plateEnderEye",
                "blockEnderObsidian",
                getModItem(Thaumcraft.ID, "blockStoneDevice", 1, 2),
                "blockEnderObsidian",
                "plateTitanium",
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 0),
                "plateTitanium");
        // Wood Spike
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "wood_spike", 2, 0),
                "craftingToolSaw",
                new ItemStack(Items.wooden_sword),
                "craftingToolScrewdriver",
                "screwWood",
                "plateWood",
                "screwWood",
                "plateWood",
                "logWood",
                "plateWood");
        // Iron Spike
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "iron_spike", 2, 0),
                "craftingToolSaw",
                new ItemStack(Items.iron_sword),
                "craftingToolScrewdriver",
                "screwIron",
                "plateAnyIron",
                "screwIron",
                "plateAnyIron",
                "blockIron",
                "plateAnyIron");
        // Gold Spike
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "gold_spike", 2, 0),
                "craftingToolSaw",
                new ItemStack(Items.golden_sword),
                "craftingToolScrewdriver",
                "screwGold",
                "plateGold",
                "screwGold",
                "plateGold",
                "blockGold",
                "plateGold");
        // Diamond Spike
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "diamond_spike", 2, 0),
                "craftingToolSaw",
                new ItemStack(Items.diamond_sword),
                "craftingToolScrewdriver",
                "screwDiamond",
                "plateDiamond",
                "screwDiamond",
                "plateDiamond",
                "blockDiamond",
                "plateDiamond");
        // Builder's Wand
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "builders_wand", 1, 0),
                null,
                null,
                "ingotInverted",
                null,
                "ingotInverted",
                null,
                "stickObsidian",
                null,
                null);
        // Super Builder's Wand
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "super_builders_wand", 1, 0),
                null,
                "ingotInverted",
                "ingotInverted",
                null,
                "ingotInverted",
                "ingotInverted",
                "stickObsidian",
                null,
                null);
        // Recall Shears
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "recall_shears", 1, 0),
                "ingotInverted",
                null,
                "ingotInverted",
                getModItem(UtilitiesInExcess.ID, "heavenly_block", 1, 0),
                new ItemStack(Items.shears),
                getModItem(UtilitiesInExcess.ID, "heavenly_block", 1, 0));
        // Liminal Sword
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "liminal_sword", 1, 0),
                null,
                "ingotInverted",
                null,
                null,
                "ingotInverted",
                null,
                null,
                getModItem(RandomThings.ID, "ingredient", 1, 1),
                null);
        // Chunchunmaru
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "chunchunmaru", 1, 0),
                null,
                getModItem(TinkerConstruct.ID, "largeSwordBlade", 1, 314),
                null,
                null,
                "ingotInverted",
                null,
                null,
                getModItem(RandomThings.ID, "ingredient", 1, 1),
                null);
        // Anti-Gravity Shovel
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "anti_gravity_shovel", 1, 0),
                null,
                "ingotInverted",
                null,
                null,
                getModItem(RandomThings.ID, "ingredient", 1, 1),
                null,
                null,
                getModItem(RandomThings.ID, "ingredient", 1, 1),
                null);
        // Erasure Pickaxe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "erasure_pickaxe", 1, 0),
                "ingotInverted",
                "ingotInverted",
                "ingotInverted",
                null,
                getModItem(RandomThings.ID, "ingredient", 1, 1),
                null,
                null,
                getModItem(RandomThings.ID, "ingredient", 1, 1),
                null);
        // Sating Axe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "sating_axe", 1, 0),
                "ingotInverted",
                "ingotInverted",
                null,
                "ingotInverted",
                getModItem(RandomThings.ID, "ingredient", 1, 1),
                null,
                null,
                getModItem(RandomThings.ID, "ingredient", 1, 1),
                null);
        // Retrograde Hoe
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "retrograde_hoe", 1, 0),
                "ingotInverted",
                "ingotInverted",
                null,
                null,
                getModItem(RandomThings.ID, "ingredient", 1, 1),
                null,
                null,
                getModItem(RandomThings.ID, "ingredient", 1, 1),
                null);

        // Assembler Quasi-Normalized Inverted Ingot
        GTValues.RA.stdBuilder()
                .itemInputs(
                        GTOreDictUnificator.get(OrePrefixes.ingot, Materials.Iron, 1L),
                        getModItem(UtilitiesInExcess.ID, "pseudo_reversion_sigil", 0, 0),
                        GTOreDictUnificator.get(OrePrefixes.gem, Materials.Diamond, 1L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "inverted_ingot", 1, 2)).nbtSensitive()
                .duration(42 * SECONDS).eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);

        TConstructHelper.removeTableRecipe(getModItem(UtilitiesInExcess.ID, "bedrockium_ingot", 1, 0));
        TConstructHelper.removeBasinRecipe(getModItem(UtilitiesInExcess.ID, "bedrockium_block", 1, 0));
        // Void Quarry
        EnderLocusRegistry.instance().addRecipe(
                getModItem(UtilitiesInExcess.ID, "void_quarry", 1, 0),
                new String[] { "ege", "pcp", "sds" },
                'e',
                "plateEuropium",
                'g',
                ItemList.Field_Generator_LuV.get(1L),
                'p',
                getModItem(UtilitiesInExcess.ID, "smart_pump", 1, 0),
                'c',
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 0),
                's',
                getModItem(UtilitiesInExcess.ID, "endspark", 1, 0),
                'd',
                ItemList.OreDrill2.get(1L));

        // Smart Pump
        EnderLocusRegistry.instance().addRecipe(
                getModItem(UtilitiesInExcess.ID, "smart_pump", 1, 0),
                new String[] { "oco", "tst", "opo" },
                'o',
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5),
                'c',
                "circuitData",
                's',
                getModItem(UtilitiesInExcess.ID, "endspark", 1, 0),
                't',
                getModItem(BuildCraftFactory.ID, "tankBlock", 1, 0),
                'p',
                ItemList.Pump_HV.get(1L));
        // Giga Torch
        EnderLocusRegistry.instance().addRecipe(
                getModItem(UtilitiesInExcess.ID, "giga_torch", 1, 0),
                new String[] { "rnh", "csc", "csc" },
                'r',
                new ItemStack(Items.potionitem, 1, 8225),
                'n',
                getModItem(Thaumcraft.ID, "ItemResource", 1, 1),
                'h',
                new ItemStack(Items.potionitem, 1, 8229),
                'c',
                getModItem(UtilitiesInExcess.ID, "chandelier", 1, 0),
                's',
                GTOreDictUnificator.get(OrePrefixes.stick, Materials.StainlessSteel, 1L));
        // Transfer Node (Energy)
        EnderLocusRegistry.instance().addRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_node_energy", 1, 0),
                new String[] { "tpt", "dud", "tpt" },
                't',
                getModItem(UtilitiesInExcess.ID, "transfer_node", 1, 0),
                'p',
                getModItem(BuildCraftTransport.ID, "item.buildcraftPipe.pipepowerdiamond", 1, 0),
                'd',
                GTOreDictUnificator.get(OrePrefixes.plate, Materials.EnderEye, 1L),
                'u',
                getModItem(UtilitiesInExcess.ID, "transfer_upgrade", 1, 8));
        // Transfer Node (Hyper Energy)
        EnderLocusRegistry.instance().addRecipe(
                getModItem(UtilitiesInExcess.ID, "transfer_node_energy", 1, 1),
                new String[] { "tdt", "dbd", "ttt" },
                't',
                getModItem(UtilitiesInExcess.ID, "transfer_node_energy", 1, 0),
                'b',
                getModItem(UtilitiesInExcess.ID, "bedrockium_ingot", 1, 0),
                'd',
                GTOreDictUnificator.get(OrePrefixes.plate, Materials.EnderEye, 1L));
        // Inverted Obsidian
        EnderLocusRegistry.instance().addRecipe(
                GregtechItemList.InvertedObsidian.get(1),
                new String[] { "rgr", "gog", "rgr" },
                'r',
                "dustRedstone",
                'g',
                "dustGlowstone",
                'o',
                "blockObsidian");
        // Void Marker
        EnderLocusRegistry.instance().addRecipe(
                getModItem(UtilitiesInExcess.ID, "void_marker", 1, 0),
                new String[] { " e ", " o ", " o " },
                'e',
                new ItemStack(Items.ender_eye),
                'o',
                getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5));

        // Compressed Block Extraction (To vanilla block)
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "compressed_cobblestone", 1, 0))
                .itemOutputs(new ItemStack(Blocks.cobblestone, 9)).duration(15 * SECONDS).eut(2)
                .addTo(extractorRecipes);
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "compressed_dirt", 1, 0))
                .itemOutputs(new ItemStack(Blocks.dirt, 9)).duration(15 * SECONDS).eut(2).addTo(extractorRecipes);
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "compressed_sand", 1, 0))
                .itemOutputs(new ItemStack(Blocks.sand, 9)).duration(15 * SECONDS).eut(2).addTo(extractorRecipes);
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "compressed_gravel", 1, 0))
                .itemOutputs(new ItemStack(Blocks.gravel, 9)).duration(15 * SECONDS).eut(2).addTo(extractorRecipes);

        // Compressed Block Extraction (Downtier)
        for (int i = 0; i < 7; i++) {
            GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "compressed_cobblestone", 1, i + 1))
                    .itemOutputs(getModItem(UtilitiesInExcess.ID, "compressed_cobblestone", 9, i))
                    .duration(15 * SECONDS).eut(2).addTo(extractorRecipes);
            GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "compressed_dirt", 1, i + 1))
                    .itemOutputs(getModItem(UtilitiesInExcess.ID, "compressed_dirt", 9, i)).duration(15 * SECONDS)
                    .eut(2).addTo(extractorRecipes);
            GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "compressed_sand", 1, i + 1))
                    .itemOutputs(getModItem(UtilitiesInExcess.ID, "compressed_sand", 9, i)).duration(15 * SECONDS)
                    .eut(2).addTo(extractorRecipes);
            GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "compressed_gravel", 1, i + 1))
                    .itemOutputs(getModItem(UtilitiesInExcess.ID, "compressed_gravel", 9, i)).duration(15 * SECONDS)
                    .eut(2).addTo(extractorRecipes);
        }

        // Compressed Block Assembly (From vanilla block)
        GTValues.RA.stdBuilder().itemInputs(new ItemStack(Blocks.cobblestone, 9)).circuit(9)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "compressed_cobblestone", 1, 0)).duration(5 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2).addTo(assemblerRecipes);
        GTValues.RA.stdBuilder().itemInputs(new ItemStack(Blocks.dirt, 9)).circuit(9)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "compressed_dirt", 1, 0)).duration(5 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2).addTo(assemblerRecipes);
        GTValues.RA.stdBuilder().itemInputs(new ItemStack(Blocks.sand, 9)).circuit(9)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "compressed_sand", 1, 0)).duration(5 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2).addTo(assemblerRecipes);
        GTValues.RA.stdBuilder().itemInputs(new ItemStack(Blocks.gravel, 9)).circuit(9)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "compressed_gravel", 1, 0)).duration(5 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2).addTo(assemblerRecipes);

        // Burnt Quartz
        GTValues.RA.stdBuilder()
                .itemInputs(
                        new ItemStack(Blocks.quartz_block),
                        GTOreDictUnificator.get(OrePrefixes.dust, Materials.AshDark, 1L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 2)).duration(4 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(alloySmelterRecipes);

        // Bedrockium Ingot (Assembler)
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "compressed_cobblestone", 4, 3),
                        new ItemStack(Blocks.diamond_block))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "bedrockium_ingot", 1, 0)).duration(30 * SECONDS)
                .eut(TierEU.RECIPE_HV / 2).addTo(assemblerRecipes);

        // Obsidian Glass
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0),
                        GTOreDictUnificator.get(OrePrefixes.dust, Materials.Obsidian, 4L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 5)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_ULV).addTo(alloySmelterRecipes);
        // Gilded Glass
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0),
                        GTOreDictUnificator.get(OrePrefixes.dust, Materials.Gold, 1L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 4)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_ULV).addTo(alloySmelterRecipes);
        // Creepy Glass
        GTValues.RA.stdBuilder()
                .itemInputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0), new ItemStack(Items.gunpowder))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 3)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_ULV).addTo(alloySmelterRecipes);
        // Glowing Glass
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0),
                        GTOreDictUnificator.get(OrePrefixes.plate, Materials.Glowstone, 4L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 7)).duration(20 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2).addTo(alloySmelterRecipes);
        // Beloved Glass
        GTValues.RA.stdBuilder()
                .itemInputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0), new ItemStack(Items.dye, 1, 9))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 8)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_ULV).addTo(alloySmelterRecipes);
        // Rimmed Glass
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0)).circuit(1)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 1)).duration(5 * SECONDS)
                .eut(TierEU.RECIPE_ULV).addTo(assemblerRecipes);
        // Bricked Glass
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0)).circuit(4)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 2)).duration(5 * SECONDS)
                .eut(TierEU.RECIPE_ULV).addTo(assemblerRecipes);
        // Vortex Glass
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0)).circuit(5)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 6)).duration(5 * SECONDS)
                .eut(TierEU.RECIPE_ULV).addTo(assemblerRecipes);
        // Tiled Glass
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0)).circuit(2)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 9)).duration(5 * SECONDS)
                .eut(TierEU.RECIPE_ULV).addTo(assemblerRecipes);
        // Dark Glass
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 0),
                        getModItem(UtilitiesInExcess.ID, "blackout_curtains", 1, 0))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 10)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2).addTo(assemblerRecipes);
        // Reinforced Dark Glass
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 10),
                        GTOreDictUnificator.get(OrePrefixes.dust, Materials.Obsidian, 4L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_glass", 1, 11)).duration(20 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        // TODO: Latticed Glass
        // Ender-Infused Obsidian
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "decorative_block", 4, 2),
                        getModItem(IndustrialCraft2.ID, "itemDensePlates", 4, 7))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 5))
                .fluidInputs(FluidRegistry.getFluidStack("ender", 500)).duration(30 * SECONDS).eut(TierEU.RECIPE_MV)
                .addTo(assemblerRecipes);
        // Convergence Crystal
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "decorative_block", 4, 5),
                        new ItemStack(Items.ender_eye, 3))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "convergence_crystal", 1, 0))
                .fluidInputs(FluidRegistry.getFluidStack("ender", 1000)).duration(20 * SECONDS).eut(TierEU.RECIPE_MV)
                .addTo(assemblerRecipes);
        // Block Update Detector
        GTValues.RA.stdBuilder()
                .itemInputs(getModItem(Railcraft.ID, "detector", 1, 2), new ItemStack(Blocks.sticky_piston))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "block_update_detector", 1, 0)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        // Advanced Block Update Detector
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "block_update_detector", 1, 0),
                        new ItemStack(Blocks.redstone_block, 4))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "advanced_block_update_detector", 1, 0))
                .duration(10 * SECONDS).eut(TierEU.RECIPE_MV).addTo(assemblerRecipes);
        // Chandelier
        GTValues.RA.stdBuilder()
                .itemInputs(
                        new ItemStack(Blocks.torch, 5),
                        GTOreDictUnificator.get(OrePrefixes.gemFlawed, Materials.Diamond, 1L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "chandelier", 1, 0))
                .fluidInputs(FluidRegistry.getFluidStack("molten.tin", 1440)).duration(30 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        // TODO: Alternate chandeliers
        // Edged Stone Bricks
        GTValues.RA.stdBuilder().itemInputs(new ItemStack(Blocks.stone, 4), new ItemStack(Blocks.stonebrick, 5))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 9, 7)).duration(9 * SECONDS).eut(4)
                .addTo(assemblerRecipes);
        // Border Stone
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 7)).circuit(4)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 8)).duration(20).eut(4)
                .addTo(assemblerRecipes);
        // Border Stone (Alternate)
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 8)).circuit(4)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 9)).duration(20).eut(4)
                .addTo(assemblerRecipes);
        // Gravel Bricks
        GTValues.RA.stdBuilder().itemInputs(new ItemStack(Blocks.gravel)).circuit(2)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 1, 6)).duration(20).eut(4)
                .addTo(assemblerRecipes);
        // Frosted Stone
        GTValues.RA.stdBuilder().itemInputs(new ItemStack(Blocks.stone), new ItemStack(Blocks.ice, 4))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 4, 4)).duration(4 * SECONDS).eut(4)
                .addTo(assemblerRecipes);
        // Sandy Glass
        GTValues.RA.stdBuilder().itemInputs(new ItemStack(Blocks.sand), new ItemStack(Blocks.glass))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 2, 3)).duration(2 * SECONDS).eut(4)
                .addTo(assemblerRecipes);
        // Sand-Infused Endstone
        GTValues.RA.stdBuilder().itemInputs(new ItemStack(Blocks.sandstone), new ItemStack(Blocks.end_stone))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 2, 1)).duration(2 * SECONDS).eut(4)
                .addTo(assemblerRecipes);
        // Gravel Road
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "decorative_block", 5, 6),
                        new ItemStack(Blocks.stone_slab, 5, 5))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "decorative_block", 5, 10)).duration(5 * SECONDS).eut(4)
                .addTo(assemblerRecipes);
        // Endspark
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "decorative_block", 4, 5),
                        getModItem(UtilitiesInExcess.ID, "magic_wood", 4, 0))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "endspark", 1, 0))
                .fluidInputs(FluidRegistry.getFluidStack("ender", 1000)).duration(1 * MINUTES).eut(TierEU.RECIPE_MV)
                .addTo(assemblerRecipes);
        // Trading Post
        GTValues.RA.stdBuilder().itemInputs(getModItem(Railcraft.ID, "machine.alpha", 1, 6), ItemList.Plank_Oak.get(4L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "trading_post", 1, 0)).duration(15 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        // Transfer Pipe
        GTValues.RA.stdBuilder().itemInputs(GTOreDictUnificator.get(OrePrefixes.plate, Materials.Steel, 2L)).circuit(2)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0))
                .fluidInputs(FluidRegistry.getFluidStack("molten.redalloy", 36)).duration(5 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(assemblerRecipes);
        // Sorting Pipe
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                        GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 1))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 3)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(assemblerRecipes);
        // Energy Pipe
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0)).circuit(1)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 7))
                .fluidInputs(FluidRegistry.getFluidStack("molten.redalloy", 216)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(assemblerRecipes);
        // Crossover Pipe
        GTValues.RA.stdBuilder().itemInputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 4, 0)).circuit(4)
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 1)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(assemblerRecipes);
        // Mod Sorting Pipe
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 3),
                        GTOreDictUnificator.get(OrePrefixes.circuit, Materials.LV, 1))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 4)).duration(15 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(assemblerRecipes);
        // Filter Pipe
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 0),
                        GTOreDictUnificator.get(OrePrefixes.circuit, Materials.MV, 1))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 2)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(assemblerRecipes);
        // Rationing Pipe
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 3),
                        GTOreDictUnificator.get(OrePrefixes.circuit, Materials.HV, 1))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 5)).duration(15 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(assemblerRecipes);
        // Energy Extraction Pipe
        GTValues.RA.stdBuilder()
                .itemInputs(
                        GTOreDictUnificator.get(OrePrefixes.plate, Materials.Electrum, 2L),
                        getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 7))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 8)).duration(15 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(assemblerRecipes);
        // Hyper-Rationing Pipe
        GTValues.RA.stdBuilder()
                .itemInputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 5), ItemList.Tool_DataStick.get(1L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 6)).duration(20 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(assemblerRecipes);
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 5),
                        GTOreDictUnificator.get(OrePrefixes.circuit, Materials.EV, 1))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "transfer_pipe", 1, 6)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).addTo(assemblerRecipes);

        // Item Trash Can
        addShapedRecipe(
                getModItem(UtilitiesInExcess.ID, "trash_can_item", 1, 0),
                "plateIron",
                "craftingToolHardHammer",
                "plateIron",
                "plateIron",
                "gemEnderPearl",
                "plateIron",
                "plateIron",
                "plateIron",
                "plateIron");
        GTValues.RA.stdBuilder()
                .itemInputs(
                        GTOreDictUnificator.get(OrePrefixes.plate, Materials.Iron, 4L),
                        new ItemStack(Items.ender_pearl))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "trash_can_item", 1, 0)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        // Fluid Trash Can
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "trash_can_item", 1, 0),
                        getModItem(BuildCraftFactory.ID, "tankBlock", 1, 0))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "trash_can_fluid", 1, 0)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        // Energy Trash Can
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(UtilitiesInExcess.ID, "trash_can_item", 1, 0),
                        getModItem(BuildCraftTransport.ID, "item.buildcraftPipe.pipepowergold", 1, 0))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "trash_can_energy", 1, 0)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        // Fire Battery
        // TODO: we reflavored this item, maybe should redo recipe as well
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(IndustrialCraft2.ID, "itemRecipePart", 2, 0),
                        GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.Iron, 4L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "fire_battery", 1, 0))
                .fluidInputs(FluidRegistry.getFluidStack("molten.tin", 144)).duration(20 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(IndustrialCraft2.ID, "itemRecipePart", 2, 0),
                        GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.Iron, 4L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "fire_battery", 1, 0))
                .fluidInputs(FluidRegistry.getFluidStack("molten.lead", 288)).duration(20 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(IndustrialCraft2.ID, "itemRecipePart", 2, 0),
                        GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.Iron, 4L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "fire_battery", 1, 0))
                .fluidInputs(FluidRegistry.getFluidStack("molten.solderingalloy", 72)).duration(20 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        // Mob Jar
        // TODO: also reflavored maybe should change slightly. Just add a bottle probably
        GTValues.RA.stdBuilder()
                .itemInputs(
                        new ItemStack(Items.ender_pearl),
                        GTOreDictUnificator.get(OrePrefixes.wireFine, Materials.Gold, 4L))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "mob_jar", 1, 0)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(assemblerRecipes);
        // Block Analyzer
        GTValues.RA.stdBuilder().itemInputs(ItemList.Tool_Scanner.get(1L), new ItemStack(Items.ender_eye))
                .itemOutputs(getModItem(UtilitiesInExcess.ID, "block_analyzer", 1, 0)).duration(30 * SECONDS)
                .eut(TierEU.RECIPE_MV).addTo(assemblerRecipes);

        // Heavenly Ring (Magic)
        InfusionRecipe heavenlyRecipe = TCHelper.addInfusionCraftingRecipe(
                "EXURINGS_CRAFTING",
                getModItem(UtilitiesInExcess.ID, "heavenly_ring_feather", 1, 0),
                30,
                new AspectList().add(Aspect.MAGIC, 256).add(Aspect.FLIGHT, 256).add(Aspect.TOOL, 128)
                        .add(TB_Aspect.SPACE, 128).add(Aspect.GREED, 64).add(Aspect.AIR, 64),
                ring.get(Ichorium),
                getModItem(ElectroMagicTools.ID, "ThaumiumWing"),
                screw.get(ElvenElementium),
                getModItem(BloodMagic.ID, "aether", 1, 0),
                getModItem(ThaumicTinkerer.ID, "kamiResource", 1, 1),
                getModItem(UtilitiesInExcess.ID, "heavenly_block", 1, 0),
                getModItem(ThaumicTinkerer.ID, "kamiResource", 1, 1),
                getModItem(UtilitiesInExcess.ID, "inverted_ingot", 1, 2),
                ItemList.QuantumStar.get(1),
                getModItem(Thaumcraft.ID, "ItemEldritchObject", 1, 3),
                ItemList.QuantumStar.get(1),
                getModItem(UtilitiesInExcess.ID, "inverted_ingot", 1, 2),
                getModItem(ThaumicTinkerer.ID, "kamiResource", 1, 1),
                getModItem(UtilitiesInExcess.ID, "heavenly_block", 1, 0),
                getModItem(ThaumicTinkerer.ID, "kamiResource", 1, 1),
                getModItem(BloodMagic.ID, "aether", 1, 0),
                screw.get(ElvenElementium));

        ItemStack[] heavenlyRingInputs = { getModItem(UtilitiesInExcess.ID, "heavenly_ring_feather", 1, 0),
                getModItem(UtilitiesInExcess.ID, "heavenly_ring_magic", 1, 0),
                getModItem(UtilitiesInExcess.ID, "heavenly_ring_fairy", 1, 0),
                getModItem(UtilitiesInExcess.ID, "heavenly_ring_dragon", 1, 0),
                getModItem(UtilitiesInExcess.ID, "heavenly_ring_metal", 1, 0) };

        for (ItemStack ringInput : heavenlyRingInputs) {
            // Feather Ring
            ThaumcraftApi.addArcaneCraftingRecipe(
                    "EXURINGS_CRAFTING",
                    getModItem(UtilitiesInExcess.ID, "heavenly_ring_feather", 1, 0),
                    new AspectList().add(Aspect.AIR, 100).add(Aspect.ORDER, 100),
                    " s ",
                    "frf",
                    " s ",
                    'r',
                    ringInput.copy(),
                    's',
                    getModItem(Thaumcraft.ID, "ItemResource", 1, 14),
                    'f',
                    getModItem(TwilightForest.ID, "item.tfFeather", 1, 0));

            // Fairy Ring
            ThaumcraftApi.addArcaneCraftingRecipe(
                    "EXURINGS_CRAFTING",
                    getModItem(UtilitiesInExcess.ID, "heavenly_ring_fairy", 1, 0),
                    new AspectList().add(Aspect.AIR, 100).add(Aspect.WATER, 100),
                    " s ",
                    "frp",
                    " s ",
                    'r',
                    ringInput.copy(),
                    's',
                    getModItem(Thaumcraft.ID, "ItemResource", 1, 14),
                    'f',
                    getModItem(Botania.ID, "flower", 1, 6),
                    'p',
                    getModItem(Botania.ID, "flower", 1, 10));

            // Dragon Ring
            ThaumcraftApi.addArcaneCraftingRecipe(
                    "EXURINGS_CRAFTING",
                    getModItem(UtilitiesInExcess.ID, "heavenly_ring_dragon", 1, 0),
                    new AspectList().add(Aspect.AIR, 100).add(Aspect.FIRE, 100),
                    " s ",
                    "frf",
                    " s ",
                    'r',
                    ringInput.copy(),
                    's',
                    getModItem(Thaumcraft.ID, "ItemResource", 1, 14),
                    'f',
                    getModItem(Botania.ID, "manaResource", 1, 9));

            // Metal Ring
            ThaumcraftApi.addArcaneCraftingRecipe(
                    "EXURINGS_CRAFTING",
                    getModItem(UtilitiesInExcess.ID, "heavenly_ring_metal", 1, 0),
                    new AspectList().add(Aspect.AIR, 100).add(Aspect.EARTH, 100),
                    " s ",
                    "frf",
                    " s ",
                    'r',
                    ringInput.copy(),
                    's',
                    getModItem(Thaumcraft.ID, "ItemResource", 1, 14),
                    'f',
                    "plateThaumium");

            // Magic Ring
            ThaumcraftApi.addArcaneCraftingRecipe(
                    "EXURINGS_CRAFTING",
                    getModItem(UtilitiesInExcess.ID, "heavenly_ring_magic", 1, 0),
                    new AspectList().add(Aspect.AIR, 100).add(Aspect.ENTROPY, 100),
                    " s ",
                    "arn",
                    " s ",
                    'r',
                    ringInput.copy(),
                    's',
                    getModItem(Thaumcraft.ID, "ItemResource", 1, 14),
                    'n',
                    getModItem(Thaumcraft.ID, "ItemResource", 1, 1),
                    'a',
                    getModItem(Thaumcraft.ID, "ItemResource", 1, 0));
        }

        new ResearchItem(
                "EXURINGS_CRAFTING",
                "NEWHORIZONS",
                new AspectList().add(Aspect.MAGIC, 20).add(Aspect.FLIGHT, 20).add(Aspect.TOOL, 10).add(Aspect.GREED, 5)
                        .add(Aspect.AIR, 5),
                0,
                8,
                3,
                getModItem(UtilitiesInExcess.ID, "heavenly_ring_magic", 1, 0))
                        .setParents("ICHORIUM", "BH_ALFHEIM", "ANGELBLOCK", "ALCHEMICCHEMSTRYSET").setConcealed()
                        .registerResearchItem();

        ThaumcraftApi.addWarpToResearch("EXURINGS_CRAFTING", 16);

        TCHelper.addResearchPage("EXURINGS_CRAFTING", new ResearchPage("tc.research_page.EXURINGS_CRAFTING.1"));
        TCHelper.addResearchPage("EXURINGS_CRAFTING", new ResearchPage(heavenlyRecipe));
        TCHelper.addResearchPage("EXURINGS_CRAFTING", new ResearchPage("tc.research_page.EXURINGS_CRAFTING.2"));

        TCHelper.addResearchPage(
                "EXURINGS_CRAFTING",
                new ResearchPage(
                        TCHelper.findArcaneRecipe(getModItem(UtilitiesInExcess.ID, "heavenly_ring_feather", 1, 0))));
        TCHelper.addResearchPage(
                "EXURINGS_CRAFTING",
                new ResearchPage(
                        TCHelper.findArcaneRecipe(getModItem(UtilitiesInExcess.ID, "heavenly_ring_fairy", 1, 0))));
        TCHelper.addResearchPage(
                "EXURINGS_CRAFTING",
                new ResearchPage(
                        TCHelper.findArcaneRecipe(getModItem(UtilitiesInExcess.ID, "heavenly_ring_dragon", 1, 0))));
        TCHelper.addResearchPage(
                "EXURINGS_CRAFTING",
                new ResearchPage(
                        TCHelper.findArcaneRecipe(getModItem(UtilitiesInExcess.ID, "heavenly_ring_metal", 1, 0))));
        TCHelper.addResearchPage(
                "EXURINGS_CRAFTING",
                new ResearchPage(
                        TCHelper.findArcaneRecipe(getModItem(UtilitiesInExcess.ID, "heavenly_ring_magic", 1, 0))));

    }
}
