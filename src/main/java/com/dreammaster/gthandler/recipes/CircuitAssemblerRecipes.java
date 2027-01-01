package com.dreammaster.gthandler.recipes;

import static com.dreammaster.scripts.IngredientFactory.getModItem;
import static gregtech.api.enums.Mods.AppliedEnergistics2;
import static gregtech.api.enums.Mods.GalacticraftCore;
import static gregtech.api.enums.Mods.GalacticraftMars;
import static gregtech.api.enums.Mods.IndustrialCraft2;
import static gregtech.api.enums.Mods.OpenComputers;
import static gregtech.api.enums.Mods.ProjectRedIllumination;
import static gregtech.api.enums.Mods.StevesCarts2;
import static gregtech.api.enums.Variants.AlteredPricing;
import static gregtech.api.recipe.RecipeEnvironment.CLEANROOM;
import static gregtech.api.recipe.RecipeMaps.circuitAssemblerRecipes;
import static gregtech.api.util.GTRecipeBuilder.EIGHTH_INGOTS;
import static gregtech.api.util.GTRecipeBuilder.HALF_INGOTS;
import static gregtech.api.util.GTRecipeBuilder.INGOTS;
import static gregtech.api.util.GTRecipeBuilder.MINUTES;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static gregtech.api.util.GTRecipeBuilder.TICKS;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

import com.dreammaster.item.NHItemList;
import com.ruling_0.materiallib.api.MaterialLibAPI;

import gregtech.api.enums.Circuits;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.TierEU;
import gregtech.api.enums.materials.FluidShapes;
import gregtech.api.enums.materials.Materials;
import gregtech.api.enums.materials.Shapes;
import gregtech.api.enums.materials.TEBlockShapes;
import gregtech.api.objects.SubstituteFluidStack;
import gregtech.api.util.GTModHandler;
import gregtech.api.util.GTUtility;

public class CircuitAssemblerRecipes implements Runnable {

    public final ItemStack[] RocketMaterial = new ItemStack[] { getModItem(GalacticraftCore.ID, "item.heavyPlating", 1),
            getModItem(GalacticraftMars.ID, "item.null", 1, 3),
            getModItem(GalacticraftMars.ID, "item.itemBasicAsteroids", 1), NHItemList.HeavyDutyPlateTier4.get(),
            NHItemList.HeavyDutyPlateTier5.get(), NHItemList.HeavyDutyPlateTier6.get(),
            NHItemList.HeavyDutyPlateTier7.get(), NHItemList.HeavyDutyPlateTier8.get() };

    public final ItemStack[] RocketChip = new ItemStack[] { NHItemList.SchematicsTier1.get(),
            NHItemList.SchematicsTier2.get(), NHItemList.SchematicsTier3.get(), NHItemList.SchematicsTier4.get(),
            NHItemList.SchematicsTier5.get(), NHItemList.SchematicsTier6.get(), NHItemList.SchematicsTier7.get(),
            NHItemList.SchematicsTier8.get(), };

    // Rocket Circuits
    public final long[] EUperRecipe = new long[] { TierEU.RECIPE_HV, // t2 = HV
            TierEU.RECIPE_EV, // t3 = EV
            TierEU.RECIPE_IV, // t4 = IV
            TierEU.RECIPE_LuV, // t5 = LuV (Gated behind Assline)
            TierEU.RECIPE_LuV, // t6 = LuV
            TierEU.RECIPE_ZPM, // t7 = ZPM
            TierEU.RECIPE_UV, // t8 = UV
    };

    public final ItemStack[] ExtraChips = new ItemStack[] { NHItemList.SchematicsMoonBuggy.get(),
            NHItemList.SchematicsCargoRocket.get(), NHItemList.SchematicsAstroMiner.get() };

    private void recipesEditedByBW() {
        nerfedRecipes();
        Fluid solderIndalloy = FluidRegistry.getFluid("molten.indalloy140") != null
                ? FluidRegistry.getFluid("molten.indalloy140")
                : FluidRegistry.getFluid("molten.solderingalloy");

        // Energy Flow Circuit

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Multifiberglass_Elite.get(1L),
                        Circuits.ZPM.get(2),
                        ItemList.Circuit_Chip_UHPIC.get(4L),
                        ItemList.Circuit_Chip_QuantumCPU.get(2L),
                        ItemList.Circuit_Chip_NanoCPU.get(2L),
                        MaterialLibAPI.getStack(Materials.SuperconductorZPM, TEBlockShapes.wireGt01, 64))
                .itemOutputs(NHItemList.HighEnergyFlowCircuit.get()).fluidInputs(new FluidStack(solderIndalloy, 288))
                .requiresEnvironment(CLEANROOM).duration(2 * MINUTES).eut(TierEU.RECIPE_IV)
                .addTo(circuitAssemblerRecipes);

        // Primitive Circuit
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nand_chip_array_0")
                .itemInputs(
                        ItemList.Circuit_Board_Phenolic_Good.get(1L),
                        ItemList.Circuit_Chip_Simple_SoC.get(1L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 1),
                        MaterialLibAPI.getStack(Materials.Copper, Shapes.wireFine, 1))
                .itemOutputs(ItemList.NandChipArray.get(1))
                .fluidInputs(SubstituteFluidStack.soldering(1 * EIGHTH_INGOTS)).duration(15 * SECONDS)
                .eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nand_chip_array_1")
                .itemInputs(
                        ItemList.Circuit_Board_Phenolic_Good.get(1L),
                        ItemList.Circuit_Chip_Simple_SoC.get(1L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 1),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, Shapes.wireFine, 1))
                .itemOutputs(ItemList.NandChipArray.get(1))
                .fluidInputs(SubstituteFluidStack.soldering(1 * EIGHTH_INGOTS)).duration(7 * SECONDS + 10 * TICKS)
                .eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nand_chip_array_2")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Chip_Simple_SoC.get(2L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 1),
                        MaterialLibAPI.getStack(Materials.Copper, Shapes.wireFine, 1))
                .itemOutputs(ItemList.NandChipArray.get(2))
                .fluidInputs(SubstituteFluidStack.soldering(1 * EIGHTH_INGOTS)).duration(15 * SECONDS)
                .eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nand_chip_array_3")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Chip_Simple_SoC.get(2L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 1),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, Shapes.wireFine, 1))
                .itemOutputs(ItemList.NandChipArray.get(2))
                .fluidInputs(SubstituteFluidStack.soldering(1 * EIGHTH_INGOTS)).duration(7 * SECONDS + 10 * TICKS)
                .eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nand_chip_array_4")
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        ItemList.Circuit_Chip_Simple_SoC.get(4L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 1),
                        MaterialLibAPI.getStack(Materials.Copper, Shapes.wireFine, 1))
                .itemOutputs(ItemList.NandChipArray.get(4))
                .fluidInputs(SubstituteFluidStack.soldering(1 * EIGHTH_INGOTS)).duration(15 * SECONDS)
                .eut(TierEU.RECIPE_EV).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nand_chip_array_5")
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        ItemList.Circuit_Chip_Simple_SoC.get(4L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 1),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, Shapes.wireFine, 1))
                .itemOutputs(ItemList.NandChipArray.get(4))
                .fluidInputs(SubstituteFluidStack.soldering(1 * EIGHTH_INGOTS)).duration(7 * SECONDS + 10 * TICKS)
                .eut(TierEU.RECIPE_EV).addTo(circuitAssemblerRecipes);

        // Basic Circuit
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/electronic_circuit")
                .itemInputs(
                        ItemList.Circuit_Board_Coated_Basic.get(1L),
                        ItemList.Circuit_Parts_Resistor.get(2L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, TEBlockShapes.wireGt01, 2),
                        ItemList.Circuit_Parts_Vacuum_Tube.get(2L))
                .itemOutputs(getModItem(IndustrialCraft2.ID, "itemPartCircuit", 1, 0))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2).addTo(circuitAssemblerRecipes);

        // Good Circuit
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/good_electronic_circuit")
                .itemInputs(
                        ItemList.Circuit_Board_Phenolic_Good.get(1L),
                        getModItem(IndustrialCraft2.ID, "itemPartCircuit", 2, 0),
                        ItemList.Circuit_Parts_Diode.get(2L),
                        MaterialLibAPI.getStack(Materials.Copper, TEBlockShapes.wireGt01, 2))
                .itemOutputs(ItemList.Circuit_Good.get(1L)).fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS))
                .duration(15 * SECONDS).eut(TierEU.RECIPE_LV).addTo(circuitAssemblerRecipes);

        // Integrated Logic Circuit
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/integrated_logic_circuit")
                .itemInputs(
                        ItemList.Circuit_Board_Coated_Basic.get(1L),
                        ItemList.Circuit_Chip_ILC.get(1L),
                        ItemList.Circuit_Parts_Resistor.get(2L),
                        ItemList.Circuit_Parts_Diode.get(2L),
                        MaterialLibAPI.getStack(Materials.Copper, Shapes.wireFine, 2),
                        MaterialLibAPI.getStack(Materials.Tin, Shapes.bolt, 2))
                .itemOutputs(ItemList.Circuit_Basic.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2).addTo(circuitAssemblerRecipes);

        // Good Integrated Circuit
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/good_integrated_logic_circuit")
                .itemInputs(
                        ItemList.Circuit_Board_Phenolic_Good.get(1L),
                        ItemList.Circuit_Basic.get(2L),
                        ItemList.Circuit_Parts_Resistor.get(4L),
                        ItemList.Circuit_Parts_Diode.get(4L),
                        MaterialLibAPI.getStack(Materials.Gold, Shapes.wireFine, 4),
                        MaterialLibAPI.getStack(Materials.Silver, Shapes.bolt, 4))
                .itemOutputs(ItemList.Circuit_Integrated_Good.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(20 * SECONDS).eut(24)
                .addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/good_integrated_logic_circuit_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Phenolic_Good.get(1L),
                        ItemList.Circuit_Basic.get(2L),
                        ItemList.Circuit_Parts_ResistorASMD.get(1L),
                        ItemList.Circuit_Parts_DiodeASMD.get(1L),
                        MaterialLibAPI.getStack(Materials.Gold, Shapes.wireFine, 4),
                        MaterialLibAPI.getStack(Materials.Silver, Shapes.bolt, 4))
                .itemOutputs(ItemList.Circuit_Integrated_Good.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS).eut(24)
                .addTo(circuitAssemblerRecipes);

        // Advanced circuit
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/advanced_circuit")
                .itemInputs(
                        ItemList.Circuit_Integrated_Good.get(1L),
                        ItemList.Circuit_Chip_ILC.get(2L),
                        ItemList.Circuit_Chip_Ram.get(2L),
                        ItemList.Circuit_Parts_Transistor.get(4L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 8),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, Shapes.bolt, 8))
                .itemOutputs(GTModHandler.getIC2Item("advancedCircuit", 1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(40 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/advanced_circuit_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Integrated_Good.get(1L),
                        ItemList.Circuit_Chip_ILC.get(2L),
                        ItemList.Circuit_Chip_Ram.get(2L),
                        ItemList.Circuit_Parts_TransistorASMD.get(1L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 8),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, Shapes.bolt, 8))
                .itemOutputs(GTModHandler.getIC2Item("advancedCircuit", 1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(20 * SECONDS)
                .eut(TierEU.RECIPE_LV).addTo(circuitAssemblerRecipes);

        // Microprocessor
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/microprocessor")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Chip_CPU.get(1L),
                        ItemList.Circuit_Parts_Resistor.get(2L),
                        ItemList.Circuit_Parts_Capacitor.get(2L),
                        ItemList.Circuit_Parts_Transistor.get(2L),
                        MaterialLibAPI.getStack(Materials.Copper, Shapes.wireFine, 2))
                .itemOutputs(ItemList.Circuit_Microprocessor.get(2L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(TierEU.RECIPE_MV / 2).addTo(circuitAssemblerRecipes);

        // Integrated Processor
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/integrated_processor")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Chip_CPU.get(1L),
                        ItemList.Circuit_Parts_Resistor.get(4L),
                        ItemList.Circuit_Parts_Capacitor.get(4L),
                        ItemList.Circuit_Parts_Transistor.get(4L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.wireFine, 4))
                .itemOutputs(ItemList.Circuit_Processor.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(TierEU.RECIPE_MV / 2).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/integrated_processor_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Chip_CPU.get(1L),
                        ItemList.Circuit_Parts_ResistorASMD.get(1L),
                        ItemList.Circuit_Parts_CapacitorASMD.get(1L),
                        ItemList.Circuit_Parts_TransistorASMD.get(1L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.wireFine, 4))
                .itemOutputs(ItemList.Circuit_Processor.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(5 * SECONDS).eut(TierEU.RECIPE_MV / 2).addTo(circuitAssemblerRecipes);

        // Processor Assembly
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/processor_assembly")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Processor.get(2L),
                        ItemList.Circuit_Parts_Coil.get(4L),
                        ItemList.Circuit_Parts_Capacitor.get(8L),
                        ItemList.Circuit_Chip_Ram.get(4L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.wireFine, 8))
                .itemOutputs(ItemList.Circuit_Computer.get(1L)).fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(20 * SECONDS).eut(TierEU.RECIPE_MV)
                .addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/processor_assembly_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Processor.get(2L),
                        ItemList.Circuit_Parts_InductorASMD.get(1L),
                        ItemList.Circuit_Parts_CapacitorASMD.get(2L),
                        ItemList.Circuit_Chip_Ram.get(4L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.wireFine, 8))
                .itemOutputs(ItemList.Circuit_Computer.get(1L)).fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(10 * SECONDS).eut(96).addTo(circuitAssemblerRecipes);

        // Workstation
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/workstation")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Advanced.get(2L),
                        ItemList.Circuit_Parts_Diode.get(4L),
                        ItemList.Circuit_Chip_Ram.get(8L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 16),
                        MaterialLibAPI.getStack(Materials.BlueAlloy, Shapes.bolt, 16))
                .itemOutputs(ItemList.Circuit_Data.get(1L)).fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(20 * SECONDS).eut(TierEU.RECIPE_MV)
                .addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/workstation_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Advanced.get(2L),
                        ItemList.Circuit_Parts_DiodeASMD.get(1L),
                        ItemList.Circuit_Chip_Ram.get(8L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 16),
                        MaterialLibAPI.getStack(Materials.BlueAlloy, Shapes.bolt, 16))
                .itemOutputs(ItemList.Circuit_Data.get(1L)).fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(10 * SECONDS).eut(TierEU.RECIPE_MV)
                .addTo(circuitAssemblerRecipes);

        // Mainframe
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/mainframe")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 2),
                        ItemList.Circuit_Data.get(2),
                        ItemList.Circuit_Parts_Coil.get(12L),
                        ItemList.Circuit_Parts_Capacitor.get(24),
                        ItemList.Circuit_Chip_Ram.get(16L),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt01, 24))
                .itemOutputs(ItemList.Circuit_Elite.get(1L)).fluidInputs(SubstituteFluidStack.soldering(2 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(1 * MINUTES + 20 * SECONDS).eut(TierEU.RECIPE_HV)
                .addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/mainframe_smd_advanced")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 2),
                        ItemList.Circuit_Data.get(2),
                        ItemList.Circuit_Parts_InductorASMD.get(3L),
                        ItemList.Circuit_Parts_CapacitorASMD.get(4L),
                        ItemList.Circuit_Chip_Ram.get(16L),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt01, 16))
                .itemOutputs(ItemList.Circuit_Elite.get(1L)).fluidInputs(SubstituteFluidStack.soldering(2 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(40 * SECONDS).eut(TierEU.RECIPE_HV)
                .addTo(circuitAssemblerRecipes);

        // Nanotech Circuits
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nano_processor_smd")
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        ItemList.Circuit_Chip_NanoCPU.get(1L),
                        ItemList.Circuit_Parts_ResistorSMD.get(8L),
                        ItemList.Circuit_Parts_CapacitorSMD.get(8L),
                        ItemList.Circuit_Parts_TransistorSMD.get(8L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 8))
                .itemOutputs(ItemList.Circuit_Nanoprocessor.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/nano_processor_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        ItemList.Circuit_Chip_NanoCPU.get(1L),
                        ItemList.Circuit_Parts_ResistorASMD.get(2L),
                        ItemList.Circuit_Parts_CapacitorASMD.get(2L),
                        ItemList.Circuit_Parts_TransistorASMD.get(2L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 8))
                .itemOutputs(ItemList.Circuit_Nanoprocessor.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(5 * SECONDS).eut(600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nano_assembly_smd")
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        ItemList.Circuit_Nanoprocessor.get(2L),
                        ItemList.Circuit_Parts_InductorSMD.get(8L),
                        ItemList.Circuit_Parts_CapacitorSMD.get(8L),
                        ItemList.Circuit_Chip_Ram.get(8L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 16))
                .itemOutputs(ItemList.Circuit_Nanocomputer.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(20 * SECONDS).eut(600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/nano_assembly_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        ItemList.Circuit_Nanoprocessor.get(2L),
                        ItemList.Circuit_Parts_InductorASMD.get(2L),
                        ItemList.Circuit_Parts_CapacitorASMD.get(2L),
                        ItemList.Circuit_Chip_Ram.get(8L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 16))
                .itemOutputs(ItemList.Circuit_Nanocomputer.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        Circuits.HV.get(2),
                        ItemList.Circuit_Chip_Ram.get(4L),
                        ItemList.Circuit_Chip_NOR.get(32L),
                        ItemList.Circuit_Chip_NAND.get(64L),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.wireFine, 32))
                .itemOutputs(ItemList.Tool_DataOrb.get(1L)).fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(20 * SECONDS).eut(1200).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nano_computer_smd")
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        ItemList.Circuit_Nanocomputer.get(2L),
                        ItemList.Circuit_Parts_DiodeSMD.get(8L),
                        ItemList.Circuit_Chip_NOR.get(4L),
                        ItemList.Circuit_Chip_Ram.get(16L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 16))
                .itemOutputs(ItemList.Circuit_Elitenanocomputer.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(20 * SECONDS).eut(600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/nano_computer_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        ItemList.Circuit_Nanocomputer.get(2L),
                        ItemList.Circuit_Parts_DiodeASMD.get(2L),
                        ItemList.Circuit_Chip_NOR.get(4L),
                        ItemList.Circuit_Chip_Ram.get(16L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 16))
                .itemOutputs(ItemList.Circuit_Elitenanocomputer.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nano_mainframe_smd")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 2),
                        ItemList.Circuit_Elitenanocomputer.get(2L),
                        ItemList.Circuit_Parts_InductorSMD.get(16L),
                        ItemList.Circuit_Parts_CapacitorSMD.get(32L),
                        ItemList.Circuit_Chip_Ram.get(16L),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt01, 32))
                .itemOutputs(ItemList.Circuit_Master.get(1L)).fluidInputs(SubstituteFluidStack.soldering(2 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(1 * MINUTES + 20 * SECONDS).eut(TierEU.RECIPE_EV)
                .addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/nano_mainframe_smd_advanced")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 2),
                        ItemList.Circuit_Elitenanocomputer.get(2L),
                        ItemList.Circuit_Parts_InductorASMD.get(4L),
                        ItemList.Circuit_Parts_CapacitorASMD.get(8L),
                        ItemList.Circuit_Chip_Ram.get(16L),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt01, 32))
                .itemOutputs(ItemList.Circuit_Master.get(1L)).fluidInputs(SubstituteFluidStack.soldering(2 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(40 * SECONDS).eut(TierEU.RECIPE_EV)
                .addTo(circuitAssemblerRecipes);
        // Quantum Circuits

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/quantum_processor_smd")
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        ItemList.Circuit_Chip_QuantumCPU.get(1L),
                        ItemList.Circuit_Chip_NanoCPU.get(1L),
                        ItemList.Circuit_Parts_CapacitorSMD.get(12L),
                        ItemList.Circuit_Parts_TransistorSMD.get(12L),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.wireFine, 16))
                .itemOutputs(ItemList.Circuit_Quantumprocessor.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(2400).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/quantum_processor_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        ItemList.Circuit_Chip_QuantumCPU.get(1L),
                        ItemList.Circuit_Chip_NanoCPU.get(1L),
                        ItemList.Circuit_Parts_CapacitorASMD.get(3L),
                        ItemList.Circuit_Parts_TransistorASMD.get(3L),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.wireFine, 16))
                .itemOutputs(ItemList.Circuit_Quantumprocessor.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(5 * SECONDS).eut(2400).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/quantum_assembly_smd")
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        ItemList.Circuit_Quantumprocessor.get(2L),
                        ItemList.Circuit_Parts_InductorSMD.get(12L),
                        ItemList.Circuit_Parts_CapacitorSMD.get(16L),
                        ItemList.Circuit_Chip_Ram.get(4L),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.wireFine, 24))
                .itemOutputs(ItemList.Circuit_Quantumcomputer.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(20 * SECONDS).eut(2400).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/quantum_assembly_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        ItemList.Circuit_Quantumprocessor.get(2L),
                        ItemList.Circuit_Parts_InductorASMD.get(3L),
                        ItemList.Circuit_Parts_CapacitorASMD.get(4L),
                        ItemList.Circuit_Chip_Ram.get(4L),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.wireFine, 24))
                .itemOutputs(ItemList.Circuit_Quantumcomputer.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(2400).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/quantum_computer_smd")
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        ItemList.Circuit_Quantumcomputer.get(2L),
                        ItemList.Circuit_Parts_DiodeSMD.get(8L),
                        ItemList.Circuit_Chip_NOR.get(4L),
                        ItemList.Circuit_Chip_Ram.get(16L),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.wireFine, 48))
                .itemOutputs(ItemList.Circuit_Masterquantumcomputer.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(20 * SECONDS).eut(2400).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/quantum_computer_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        ItemList.Circuit_Quantumcomputer.get(2L),
                        ItemList.Circuit_Parts_DiodeASMD.get(2L),
                        ItemList.Circuit_Chip_NOR.get(4L),
                        ItemList.Circuit_Chip_Ram.get(16L),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.wireFine, 48))
                .itemOutputs(ItemList.Circuit_Masterquantumcomputer.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(2400).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/quantum_mainframe_smd")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 2),
                        ItemList.Circuit_Masterquantumcomputer.get(2L),
                        ItemList.Circuit_Parts_InductorSMD.get(24),
                        ItemList.Circuit_Parts_CapacitorSMD.get(48L),
                        ItemList.Circuit_Chip_Ram.get(24),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt01, 48))
                .itemOutputs(ItemList.Circuit_Quantummainframe.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(1 * MINUTES + 20 * SECONDS).eut(TierEU.RECIPE_IV).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/quantum_mainframe_smd_advanced")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 2),
                        ItemList.Circuit_Masterquantumcomputer.get(2L),
                        ItemList.Circuit_Parts_InductorASMD.get(6L),
                        ItemList.Circuit_Parts_CapacitorASMD.get(12L),
                        ItemList.Circuit_Chip_Ram.get(24),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt01, 48))
                .itemOutputs(ItemList.Circuit_Quantummainframe.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(40 * SECONDS).eut(TierEU.RECIPE_IV).addTo(circuitAssemblerRecipes);

        // SoC
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/microprocessor_soc")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Chip_SoC.get(1L),
                        MaterialLibAPI.getStack(Materials.Copper, Shapes.wireFine, 2),
                        MaterialLibAPI.getStack(Materials.Copper, Shapes.bolt, 2))
                .itemOutputs(ItemList.Circuit_Microprocessor.get(2L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(2 * SECONDS + 10 * TICKS).eut(600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/integrated_processor_soc")
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Chip_SoC.get(1L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.wireFine, 4),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, Shapes.bolt, 4))
                .itemOutputs(ItemList.Circuit_Processor.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(2 * SECONDS + 10 * TICKS).eut(2400).addTo(circuitAssemblerRecipes);
    }

    private void nerfedRecipes() {
        Fluid solderIndalloy = FluidRegistry.getFluid("molten.indalloy140");
        Fluid solderUEV = FluidRegistry.getFluid("molten.mutatedlivingsolder");

        // SoC for nano, quantum
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/nano_processor_soc")
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(6),
                        ItemList.Circuit_Chip_SoC2.get(6),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 48),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.bolt, 48))
                .itemOutputs(ItemList.Circuit_Nanoprocessor.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(9600).addTo(circuitAssemblerRecipes);

        // Todo: find why the fine wires are 64 here and not 48 like the others.
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/quantum_processor_soc")
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(6),
                        ItemList.Circuit_Chip_SoC2.get(6),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.wireFine, 64),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.bolt, 48))
                .itemOutputs(ItemList.Circuit_Quantumprocessor.get(1L))
                .fluidInputs(new FluidStack(solderIndalloy, 2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(38400).addTo(circuitAssemblerRecipes);

        // Crystal processor
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/crystal_processor")
                .itemInputs(
                        ItemList.Circuit_Board_Multifiberglass_Elite.get(6),
                        ItemList.Circuit_Chip_CrystalCPU.get(6),
                        ItemList.Circuit_Chip_NanoCPU.get(12),
                        ItemList.Circuit_Parts_CapacitorASMD.get(36),
                        ItemList.Circuit_Parts_TransistorASMD.get(36),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.wireFine, 48))
                .itemOutputs(ItemList.Circuit_Crystalprocessor.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(20 * SECONDS).eut(9600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/crystal_processor_soc")
                .itemInputs(
                        ItemList.Circuit_Board_Multifiberglass_Elite.get(6),
                        ItemList.Circuit_Chip_CrystalSoC.get(6),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.wireFine, 48),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, Shapes.bolt, 48))
                .itemOutputs(ItemList.Circuit_Crystalprocessor.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(153600).addTo(circuitAssemblerRecipes);

        // Crystal Assembly
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/crystal_assembly")
                .itemInputs(
                        ItemList.Circuit_Board_Multifiberglass_Elite.get(6),
                        ItemList.Circuit_Crystalprocessor.get(2),
                        ItemList.Circuit_Parts_InductorASMD.get(36),
                        ItemList.Circuit_Parts_CapacitorASMD.get(48),
                        ItemList.Circuit_Chip_Ram.get(64),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.wireFine, 64))
                .itemOutputs(ItemList.Circuit_Crystalcomputer.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 4 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(40 * SECONDS).eut(9600).addTo(circuitAssemblerRecipes);

        // Crystal Supercomputer
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/crystal_computer")
                .itemInputs(
                        ItemList.Circuit_Board_Multifiberglass_Elite.get(6),
                        ItemList.Circuit_Crystalcomputer.get(2),
                        ItemList.Circuit_Chip_Ram.get(24),
                        ItemList.Circuit_Chip_NOR.get(64),
                        ItemList.Circuit_Chip_NAND.get(64),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.wireFine, 64))
                .itemOutputs(ItemList.Circuit_Ultimatecrystalcomputer.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 4 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(1 * MINUTES + 20 * SECONDS).eut(9600).addTo(circuitAssemblerRecipes);

        // Crystal Mainframe
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/crystal_mainframe")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 12),
                        ItemList.Circuit_Ultimatecrystalcomputer.get(2),
                        ItemList.Circuit_Parts_InductorASMD.get(48),
                        ItemList.Circuit_Parts_CapacitorASMD.get(64),
                        ItemList.Circuit_Chip_Ram.get(64),
                        MaterialLibAPI.getStack(Materials.SuperconductorLuV, TEBlockShapes.wireGt01, 64))
                .itemOutputs(ItemList.Circuit_Crystalmainframe.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 8 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(2 * MINUTES + 40 * SECONDS).eut(TierEU.RECIPE_LuV).addTo(circuitAssemblerRecipes);

        // Wetware Processor
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/wetware_processor_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Chip_NeuroCPU.get(6),
                        ItemList.Circuit_Chip_CrystalCPU.get(6),
                        ItemList.Circuit_Chip_NanoCPU.get(6),
                        ItemList.Circuit_Parts_CapacitorASMD.get(48),
                        ItemList.Circuit_Parts_TransistorASMD.get(48),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, Shapes.wireFine, 48))
                .itemOutputs(ItemList.Circuit_Neuroprocessor.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(40 * SECONDS).eut(38400).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/wetware_processor_smd_optical")
                .itemInputs(
                        ItemList.Circuit_Chip_NeuroCPU.get(6),
                        ItemList.Circuit_Chip_CrystalCPU.get(6),
                        ItemList.Circuit_Chip_NanoCPU.get(6),
                        ItemList.Circuit_Parts_CapacitorXSMD.get(12),
                        ItemList.Circuit_Parts_TransistorXSMD.get(12),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, Shapes.wireFine, 48))
                .itemOutputs(ItemList.Circuit_Neuroprocessor.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(5 * SECONDS).eut(153600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/wetware_processor_soc")
                .itemInputs(
                        ItemList.Circuit_Board_Wetware_Extreme.get(6),
                        ItemList.Circuit_Parts_Crystal_Chip_Wetware.get(6),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, Shapes.wireFine, 48),
                        MaterialLibAPI.getStack(Materials.CosmicNeutronium, Shapes.bolt, 48))
                .itemOutputs(ItemList.Circuit_Neuroprocessor.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 4 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(614400).addTo(circuitAssemblerRecipes);

        // Wetware Assembly
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/wetware_assembly_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Wetware_Extreme.get(6),
                        ItemList.Circuit_Neuroprocessor.get(2),
                        ItemList.Circuit_Parts_InductorASMD.get(48),
                        ItemList.Circuit_Parts_CapacitorASMD.get(64),
                        ItemList.Circuit_Chip_Ram.get(64),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, Shapes.wireFine, 64))
                .itemOutputs(ItemList.Circuit_Wetwarecomputer.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 4 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(1 * MINUTES).eut(38400).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/wetware_assembly_smd_optical")
                .itemInputs(
                        ItemList.Circuit_Board_Wetware_Extreme.get(6),
                        ItemList.Circuit_Neuroprocessor.get(2),
                        ItemList.Circuit_Parts_InductorXSMD.get(12),
                        ItemList.Circuit_Parts_CapacitorXSMD.get(18),
                        ItemList.Circuit_Chip_Ram.get(64),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, Shapes.wireFine, 64))
                .itemOutputs(ItemList.Circuit_Wetwarecomputer.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 4 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(7 * SECONDS + 8 * TICKS).eut(153600).addTo(circuitAssemblerRecipes);

        // Wetware Supercomputer
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/wetware_computer_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Wetware_Extreme.get(12),
                        ItemList.Circuit_Wetwarecomputer.get(2),
                        ItemList.Circuit_Parts_DiodeASMD.get(48),
                        ItemList.Circuit_Chip_NOR.get(64),
                        ItemList.Circuit_Chip_Ram.get(64),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, Shapes.wireFine, 64))
                .itemOutputs(ItemList.Circuit_Wetwaresupercomputer.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 4 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(2 * MINUTES).eut(38400).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/wetware_computer_smd_optical")
                .itemInputs(
                        ItemList.Circuit_Board_Wetware_Extreme.get(12),
                        ItemList.Circuit_Wetwarecomputer.get(2),
                        ItemList.Circuit_Parts_DiodeXSMD.get(12),
                        ItemList.Circuit_Chip_NOR.get(64),
                        ItemList.Circuit_Chip_Ram.get(64),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, Shapes.wireFine, 64))
                .itemOutputs(ItemList.Circuit_Wetwaresupercomputer.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 4 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(15 * SECONDS).eut(153600).addTo(circuitAssemblerRecipes);

        // Bio Processor
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/bio_processor_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Chip_BioCPU.get(6),
                        ItemList.Circuit_Chip_CrystalSoC2.get(6),
                        ItemList.Circuit_Chip_NanoCPU.get(12),
                        ItemList.Circuit_Parts_CapacitorASMD.get(64),
                        ItemList.Circuit_Parts_TransistorASMD.get(64),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.wireFine, 64))
                .itemOutputs(ItemList.Circuit_Bioprocessor.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(1 * MINUTES).eut(153600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/bio_processor_smd_optical")
                .itemInputs(
                        ItemList.Circuit_Chip_BioCPU.get(6),
                        ItemList.Circuit_Chip_CrystalSoC2.get(6),
                        ItemList.Circuit_Chip_NanoCPU.get(12),
                        ItemList.Circuit_Parts_CapacitorXSMD.get(18),
                        ItemList.Circuit_Parts_TransistorXSMD.get(18),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.wireFine, 64))
                .itemOutputs(ItemList.Circuit_Bioprocessor.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(7 * SECONDS + 8 * TICKS).eut(614400).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/bio_processor_soc")
                .itemInputs(
                        ItemList.Circuit_Board_Bio_Ultra.get(6),
                        ItemList.Circuit_Parts_Chip_Bioware.get(6),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.wireFine, 64),
                        MaterialLibAPI.getStack(Materials.ChromaticGlass, Shapes.bolt, 48))
                .itemOutputs(ItemList.Circuit_Bioprocessor.get(1)).fluidInputs(new FluidStack(solderUEV, 4 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(15 * SECONDS).eut(2457600).addTo(circuitAssemblerRecipes);

        // Bioware Assembly
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing)
                .recipeID("circuitassembler/bio_assembly_smd_advanced")
                .itemInputs(
                        ItemList.Circuit_Board_Bio_Ultra.get(6),
                        ItemList.Circuit_Bioprocessor.get(2),
                        ItemList.Circuit_Parts_InductorASMD.get(64),
                        ItemList.Circuit_Parts_CapacitorASMD.get(64),
                        ItemList.Circuit_Chip_Ram.get(64),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.wireFine, 64))
                .itemOutputs(ItemList.Circuit_Biowarecomputer.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 4 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(1 * MINUTES + 20 * SECONDS).eut(153600).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/bio_assembly_smd_optical")
                .itemInputs(
                        ItemList.Circuit_Board_Bio_Ultra.get(6),
                        ItemList.Circuit_Bioprocessor.get(2),
                        ItemList.Circuit_Parts_InductorXSMD.get(18),
                        ItemList.Circuit_Parts_CapacitorXSMD.get(24),
                        ItemList.Circuit_Chip_Ram.get(64),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.wireFine, 64))
                .itemOutputs(ItemList.Circuit_Biowarecomputer.get(1))
                .fluidInputs(new FluidStack(solderIndalloy, 4 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).eut(614400).addTo(circuitAssemblerRecipes);

        // Optical Processor
        GTValues.RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("circuitassembler/optical_processor")
                .itemInputs(
                        ItemList.Optically_Perfected_CPU.get(6),
                        ItemList.Optically_Compatible_Memory.get(12),
                        ItemList.Circuit_Parts_CapacitorXSMD.get(64),
                        ItemList.Circuit_Parts_DiodeXSMD.get(64),
                        tectech.thing.CustomItemList.DATApipe.get(24),
                        MaterialLibAPI.getStack(Materials.EnrichedHolmium, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_OpticalProcessor.get(1L))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.MutatedLivingSolder, FluidShapes.fluidGt, 8 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(80 * SECONDS).eut(614400).addTo(circuitAssemblerRecipes);
    }

    @Override
    public void run() {
        recipesEditedByBW();
        this.solderingMaterials();
        // Wetware Board

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Multifiberglass.get(16L),
                        ItemList.Circuit_Parts_PetriDish.get(1L),
                        ItemList.Electric_Pump_LuV.get(1L),
                        ItemList.Sensor_IV.get(1L),
                        Circuits.IV.get(1),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.foil, 16))
                .itemOutputs(ItemList.Circuit_Board_Wetware.get(16L))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.GrowthMediumSterilized, FluidShapes.fluidGt, 4000))
                .requiresEnvironment(CLEANROOM).duration(60 * SECONDS).eut(TierEU.RECIPE_LuV)
                .addTo(circuitAssemblerRecipes);
        // Bio Board

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Wetware.get(32L),
                        ItemList.Circuit_Parts_PetriDish.get(8L),
                        ItemList.Electric_Pump_UV.get(1L),
                        ItemList.Sensor_LuV.get(2L),
                        Circuits.UV.get(1),
                        MaterialLibAPI.getStack(Materials.Neutronium, Shapes.foil, 32))
                .itemOutputs(ItemList.Circuit_Board_Bio.get(32L))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.BioMediumSterilized, FluidShapes.fluidGt, 16000))
                .requiresEnvironment(CLEANROOM).duration(60 * SECONDS).eut(TierEU.RECIPE_UV)
                .addTo(circuitAssemblerRecipes);

        // 1k ME Storage Component
        GTValues.RA.stdBuilder()
                .itemInputs(
                        Circuits.ULV.get(2),
                        NHItemList.ChargedCertusQuartzDust.get(2),
                        NHItemList.LogicProcessorItemGoldCore.get(),
                        ItemList.Circuit_Board_Basic.get(1))
                .circuit(1).itemOutputs(getModItem(AppliedEnergistics2.ID, "item.ItemMultiMaterial", 1, 35))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_LV).requireMods(AppliedEnergistics2).addTo(circuitAssemblerRecipes);
        // 4k ME Storage Component
        GTValues.RA.stdBuilder()
                .itemInputs(
                        Circuits.LV.get(4),
                        Circuits.ULV.get(16),
                        NHItemList.LogicProcessorItemGoldCore.get(),
                        ItemList.Circuit_Board_Coated_Basic.get(1))
                .circuit(1).itemOutputs(getModItem(AppliedEnergistics2.ID, "item.ItemMultiMaterial", 1, 36))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).requireMods(AppliedEnergistics2).eut(TierEU.RECIPE_LV)
                .addTo(circuitAssemblerRecipes);

        // 16k ME Storage Component
        GTValues.RA.stdBuilder()
                .itemInputs(
                        Circuits.MV.get(4),
                        Circuits.LV.get(16),
                        NHItemList.EngineeringProcessorItemDiamondCore.get(),
                        ItemList.Circuit_Board_Phenolic_Good.get(1))
                .circuit(1).itemOutputs(getModItem(AppliedEnergistics2.ID, "item.ItemMultiMaterial", 1, 37))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).requireMods(AppliedEnergistics2).eut(TierEU.RECIPE_MV)
                .addTo(circuitAssemblerRecipes);

        // 64k ME Storage Component
        GTValues.RA.stdBuilder()
                .itemInputs(
                        Circuits.HV.get(4),
                        Circuits.MV.get(16),
                        NHItemList.EngineeringProcessorItemDiamondCore.get(),
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1))
                .circuit(1).itemOutputs(getModItem(AppliedEnergistics2.ID, "item.ItemMultiMaterial", 1, 38))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).requireMods(AppliedEnergistics2).eut(TierEU.RECIPE_HV)
                .addTo(circuitAssemblerRecipes);

        // 2^3 Spatial Component
        GTValues.RA.stdBuilder()
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Glowstone, Shapes.plate, 2),
                        getModItem(AppliedEnergistics2.ID, "item.ItemMultiMaterial", 2, 9), // fluix pearl
                        NHItemList.EngineeringProcessorSpatialPulsatingCore.get())
                .circuit(1).itemOutputs(getModItem(AppliedEnergistics2.ID, "item.ItemMultiMaterial", 1, 32))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).requireMods(AppliedEnergistics2).eut(TierEU.RECIPE_HV)
                .addTo(circuitAssemblerRecipes);

        // 16^3 Spatial Component
        GTValues.RA.stdBuilder()
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.EnderPearl, Shapes.plate, 4),
                        MaterialLibAPI.getStack(Materials.Glowstone, Shapes.plate, 16),
                        getModItem(AppliedEnergistics2.ID, "item.ItemMultiMaterial", 4, 9), // fluix pearl
                        NHItemList.EngineeringProcessorSpatialPulsatingCore.get(2))
                .circuit(2).itemOutputs(getModItem(AppliedEnergistics2.ID, "item.ItemMultiMaterial", 1, 33))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).requireMods(AppliedEnergistics2).eut(TierEU.RECIPE_HV)
                .addTo(circuitAssemblerRecipes);

        // 128^3 Spatial Component
        GTValues.RA.stdBuilder()
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.EnderEye, Shapes.plate, 4),
                        MaterialLibAPI.getStack(Materials.EnderPearl, Shapes.plate, 16),
                        getModItem(AppliedEnergistics2.ID, "item.ItemMultiMaterial", 8, 9), // fluix pearl
                        NHItemList.EngineeringProcessorSpatialPulsatingCore.get(4))
                .circuit(2).itemOutputs(getModItem(AppliedEnergistics2.ID, "item.ItemMultiMaterial", 1, 34))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(10 * SECONDS).requireMods(AppliedEnergistics2).eut(TierEU.RECIPE_HV)
                .addTo(circuitAssemblerRecipes);
    }

    public void solderingMaterials() {

        // Rocket Circuits

        GTValues.RA.stdBuilder().itemInputs(RocketMaterial[0], Circuits.EV.get(1)).circuit(1).itemOutputs(RocketChip[0])
                .fluidInputs(SubstituteFluidStack.soldering(2 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(7 * MINUTES + 30 * SECONDS).eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);

        for (int i = 2; i < 9; ++i) {
            ItemStack DataStickWScheme = ItemList.Tool_DataStick.get(1L);
            DataStickWScheme
                    .setTagCompound(GTUtility.getNBTContainingShort(new NBTTagCompound(), "rocket_tier", (short) i));

            GTValues.RA.stdBuilder()
                    .itemInputs(RocketMaterial[(i - 1)], Circuits.IV.get(1), DataStickWScheme.splitStack(0)).circuit(1)
                    .itemOutputs(RocketChip[(i - 1)]).fluidInputs(SubstituteFluidStack.soldering(2 * INGOTS))
                    .requiresEnvironment(CLEANROOM).duration(7 * MINUTES + 30 * SECONDS).eut(EUperRecipe[(i - 2)])
                    .addTo(circuitAssemblerRecipes);
        }

        for (int i = 0; i < 3; ++i) {
            ItemStack DataStickWScheme = ItemList.Tool_DataStick.get(1L);
            DataStickWScheme.setTagCompound(
                    GTUtility.getNBTContainingShort(new NBTTagCompound(), "rocket_tier", (short) (i + 100)));
            int rocketTier = Math.min(i + 2, 3);
            GTValues.RA.stdBuilder()
                    .itemInputs(RocketMaterial[rocketTier - 1], Circuits.IV.get(1), DataStickWScheme.splitStack(0))
                    .circuit(Math.max(i + 1, 2)).itemOutputs(ExtraChips[i])
                    .fluidInputs(SubstituteFluidStack.soldering(2 * INGOTS)).requiresEnvironment(CLEANROOM)
                    .duration(7 * MINUTES + 30 * SECONDS).eut(EUperRecipe[rocketTier - 2])
                    .addTo(circuitAssemblerRecipes);

        }

        // Data stick
        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Chip_CPU.get(2L),
                        ItemList.Circuit_Chip_NAND.get(32L),
                        ItemList.Circuit_Chip_Ram.get(4L),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.wireFine, 16),
                        MaterialLibAPI.getStack(Materials.Polyethylene, Shapes.plate, 4))
                .itemOutputs(ItemList.Tool_DataStick.get(1L)).fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS))
                .requiresEnvironment(CLEANROOM).duration(20 * SECONDS).eut(90).addTo(circuitAssemblerRecipes);

        // Lapo orbs

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        ItemList.Circuit_Chip_PIC.get(4L),
                        ItemList.Circuit_Parts_Crystal_Chip_Master.get(24L),
                        ItemList.Circuit_Chip_NanoCPU.get(2L),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.wireFine, 16),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.plate, 8))
                .itemOutputs(ItemList.Energy_LapotronicOrb.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(25 * SECONDS + 12 * TICKS).eut(TierEU.RECIPE_EV / 2).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        ItemList.Circuit_Chip_HPIC.get(4L),
                        ItemList.Energy_LapotronicOrb.get(8L),
                        ItemList.Circuit_Chip_QuantumCPU.get(2L),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.wireFine, 16),
                        MaterialLibAPI.getStack(Materials.NaquadahAlloy, Shapes.plate, 16))
                .itemOutputs(ItemList.Energy_LapotronicOrb2.get(1L))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).requiresEnvironment(CLEANROOM)
                .duration(51 * SECONDS + 4 * TICKS).eut(TierEU.RECIPE_IV / 2).addTo(circuitAssemblerRecipes);

        // PCBs Steve Carts
        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Coated_Basic.get(1L),
                        Circuits.LV.get(1),
                        MaterialLibAPI.getStack(Materials.Gold, Shapes.wireFine, 8))
                .circuit(2).itemOutputs(getModItem(StevesCarts2.ID, "ModuleComponents", 1, 9))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .requireMods(StevesCarts2).eut(TierEU.RECIPE_LV).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Phenolic_Good.get(1L),
                        getModItem(StevesCarts2.ID, "ModuleComponents", 2, 9),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.wireFine, 16))
                .circuit(2).itemOutputs(getModItem(StevesCarts2.ID, "ModuleComponents", 1, 16))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).duration(20 * SECONDS)
                .requireMods(StevesCarts2).eut(TierEU.RECIPE_LV).addTo(circuitAssemblerRecipes);

        // OC Parts

        // ALU

        GTValues.RA.stdBuilder()
                .itemInputs(ItemList.Circuit_Board_Plastic_Advanced.get(1L), ItemList.Circuit_Chip_ILC.get(16L))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 2, 27))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(20 * SECONDS)
                .eut(TierEU.RECIPE_MV / 2).requireMods(OpenComputers).addTo(circuitAssemblerRecipes);
        // CU

        GTValues.RA.stdBuilder().itemInputs(ItemList.Circuit_Parts_Transistor.get(4L), Circuits.MV.get(1)).circuit(1)
                .itemOutputs(getModItem(OpenComputers.ID, "item", 1, 28))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_LV).addTo(circuitAssemblerRecipes);

        // Analyser

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Tool_Scanner.get(1L),
                        getModItem(OpenComputers.ID, "item", 2, 25),
                        ItemList.Circuit_Parts_Transistor.get(2L),
                        ItemList.Sensor_HV.get(1L))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 0))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(15 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);

        // CPU 1

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 8, 27),
                        getModItem(OpenComputers.ID, "item", 1, 28),
                        Circuits.MV.get(1),
                        MaterialLibAPI.getStack(Materials.Aluminium, Shapes.itemCasing, 1))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 29))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // CPU 2

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 12, 27),
                        getModItem(OpenComputers.ID, "item", 2, 28),
                        Circuits.HV.get(1),
                        MaterialLibAPI.getStack(Materials.Aluminium, Shapes.itemCasing, 1))
                .circuit(2).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 42))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // CPU 3

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 16, 27),
                        getModItem(OpenComputers.ID, "item", 4, 28),
                        Circuits.EV.get(1),
                        MaterialLibAPI.getStack(Materials.Aluminium, Shapes.itemCasing, 1))
                .circuit(3).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 43))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // Graphics Card 1

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 33),
                        getModItem(OpenComputers.ID, "item", 8, 27),
                        getModItem(OpenComputers.ID, "item", 1, 28),
                        getModItem(OpenComputers.ID, "item", 1, 24),
                        getModItem(OpenComputers.ID, "item", 1, 1))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 8))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).duration(20 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // Graphics Card 2

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 33),
                        getModItem(OpenComputers.ID, "item", 16, 27),
                        getModItem(OpenComputers.ID, "item", 2, 28),
                        getModItem(OpenComputers.ID, "item", 2, 25),
                        getModItem(OpenComputers.ID, "item", 1, 2))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 9))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).duration(20 * SECONDS)
                .eut(TierEU.RECIPE_HV / 2).requireMods(OpenComputers).addTo(circuitAssemblerRecipes);
        // Graphics Card 3

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 33),
                        getModItem(OpenComputers.ID, "item", 32, 27),
                        getModItem(OpenComputers.ID, "item", 4, 28),
                        getModItem(OpenComputers.ID, "item", 4, 26),
                        getModItem(OpenComputers.ID, "item", 1, 38))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 10))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).duration(20 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);
        // Internet Crad

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 13),
                        getModItem(OpenComputers.ID, "item", 1, 48),
                        getModItem(OpenComputers.ID, "item", 1, 26),
                        MaterialLibAPI.getStack(Materials.Obsidian, Shapes.plate, 1),
                        getModItem(ProjectRedIllumination.ID, "projectred.illumination.lightbutton", 1, 14))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 44))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).duration(20 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);
        // APU T1

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 32, 27),
                        getModItem(OpenComputers.ID, "item", 4, 28),
                        Circuits.EV.get(1),
                        MaterialLibAPI.getStack(Materials.Aluminium, Shapes.itemCasing, 1))
                .circuit(2).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 101))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_HV / 2).requireMods(OpenComputers).addTo(circuitAssemblerRecipes);
        // APU T2

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 64, 27),
                        getModItem(OpenComputers.ID, "item", 8, 28),
                        Circuits.IV.get(1),
                        MaterialLibAPI.getStack(Materials.Aluminium, Shapes.itemCasing, 1))
                .circuit(3).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 102))
                .fluidInputs(SubstituteFluidStack.soldering(1 * INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);
        // EEPROM

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        getModItem(OpenComputers.ID, "item", 1, 24),
                        ItemList.Circuit_Parts_Transistor.get(6L),
                        MaterialLibAPI.getStack(Materials.Gold, Shapes.foil, 1))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "eeprom", 1, 0))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);

        // RAM 1

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Chip_Ram.get(16L),
                        getModItem(OpenComputers.ID, "item", 2, 24),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 16))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 1))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(12 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV / 2).addTo(circuitAssemblerRecipes);
        // RAM 1.5

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        ItemList.Circuit_Chip_Ram.get(32L),
                        getModItem(OpenComputers.ID, "item", 4, 24),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 16))
                .circuit(2).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 50))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(12 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // RAM 2

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        ItemList.Circuit_Chip_Ram.get(64L),
                        getModItem(OpenComputers.ID, "item", 2, 25),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 16))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 2))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(12 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV / 2).addTo(circuitAssemblerRecipes);
        // RAM 2.5

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        ItemList.Circuit_Chip_Ram.get(64L),
                        ItemList.Circuit_Chip_NAND.get(16L),
                        getModItem(OpenComputers.ID, "item", 4, 25),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 16))
                .circuit(2).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 3))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(12 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);
        // RAM 3

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        ItemList.Circuit_Chip_Ram.get(64L),
                        ItemList.Circuit_Chip_NAND.get(32L),
                        getModItem(OpenComputers.ID, "item", 2, 26),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 16))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 38))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(12 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_EV / 2).addTo(circuitAssemblerRecipes);
        // RAM 3.5

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        ItemList.Circuit_Chip_Ram.get(64L),
                        ItemList.Circuit_Chip_NAND.get(64L),
                        getModItem(OpenComputers.ID, "item", 4, 26),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 16))
                .circuit(2).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 39))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(12 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_EV).addTo(circuitAssemblerRecipes);

        // Microchip T1
        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        Circuits.MV.get(1),
                        ItemList.Circuit_Parts_Transistor.get(4L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 4))
                .circuit(2).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 24))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(15 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        Circuits.MV.get(1),
                        ItemList.Circuit_Parts_TransistorASMD.get(1L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 4))
                .circuit(3).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 24))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(7 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);

        // Microchip T2
        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        Circuits.HV.get(1),
                        ItemList.Circuit_Parts_Transistor.get(8L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 8))
                .circuit(2).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 25))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(15 * SECONDS)
                .eut(TierEU.RECIPE_HV / 2).requireMods(OpenComputers).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        Circuits.HV.get(1),
                        ItemList.Circuit_Parts_TransistorASMD.get(2L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 8))
                .circuit(3).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 25))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(7 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV / 2).addTo(circuitAssemblerRecipes);

        // Microchip T3
        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        Circuits.EV.get(1),
                        ItemList.Circuit_Parts_Transistor.get(16L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 16))
                .circuit(2).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 26))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(15 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        Circuits.EV.get(1),
                        ItemList.Circuit_Parts_TransistorASMD.get(4L),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 16))
                .circuit(3).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 26))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(7 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);
        // network card

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 33),
                        getModItem(OpenComputers.ID, "cable", 2, 0),
                        getModItem(OpenComputers.ID, "item", 1, 26),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.bolt, 8))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 11))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // tps card

        GTValues.RA.stdBuilder()
                .itemInputs(
                        new ItemStack(Items.clock, 1),
                        getModItem(OpenComputers.ID, "item", 1, 66),
                        ItemList.Emitter_HV.get(1L),
                        ItemList.Sensor_HV.get(1L),
                        Circuits.HV.get(2))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 117))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // wlan card1

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 11),
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        getModItem(OpenComputers.ID, "item", 1, 25),
                        ItemList.Emitter_LV.get(1L),
                        ItemList.Sensor_LV.get(1L))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 113))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // wlan card2

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 11),
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        getModItem(OpenComputers.ID, "item", 1, 26),
                        ItemList.Emitter_HV.get(1L),
                        ItemList.Sensor_HV.get(1L))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 13))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_HV / 2).requireMods(OpenComputers).addTo(circuitAssemblerRecipes);
        // World sensor card

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 33),
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        getModItem(OpenComputers.ID, "item", 1, 25),
                        getModItem(GalacticraftCore.ID, "item.sensorLens", 2, 0))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 89))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // redstone card 1

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 33),
                        getModItem(OpenComputers.ID, "item", 2, 24),
                        getModItem(OpenComputers.ID, "cable", 2, 0),
                        ItemList.Circuit_Chip_ILC.get(4L),
                        new ItemStack(Blocks.redstone_torch, 2))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 66))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // redstone card 2

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 33),
                        getModItem(OpenComputers.ID, "item", 2, 25),
                        getModItem(OpenComputers.ID, "cable", 2, 0),
                        ItemList.Circuit_Chip_ILC.get(16L),
                        new ItemStack(Blocks.redstone_torch, 4))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 12))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(10 * SECONDS)
                .eut(TierEU.RECIPE_HV / 2).requireMods(OpenComputers).addTo(circuitAssemblerRecipes);
        // data card 1

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 33),
                        getModItem(OpenComputers.ID, "item", 1, 24),
                        getModItem(OpenComputers.ID, "item", 4, 27),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.bolt, 8))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 104))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(15 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // data card 2

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 33),
                        getModItem(OpenComputers.ID, "item", 1, 25),
                        getModItem(OpenComputers.ID, "item", 1, 29),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.bolt, 16))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 105))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(15 * SECONDS).eut(156)
                .requireMods(OpenComputers).addTo(circuitAssemblerRecipes);
        // data card 3

        GTValues.RA.stdBuilder()
                .itemInputs(
                        getModItem(OpenComputers.ID, "item", 1, 33),
                        getModItem(OpenComputers.ID, "item", 1, 26),
                        getModItem(OpenComputers.ID, "item", 1, 42),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.bolt, 32))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 106))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(15 * SECONDS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);
        // component bus t1

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Plastic_Advanced.get(1L),
                        getModItem(OpenComputers.ID, "item", 2, 24),
                        getModItem(OpenComputers.ID, "item", 1, 28),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 4))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 70))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(12 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_MV).addTo(circuitAssemblerRecipes);
        // component bus t2

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Epoxy_Advanced.get(1L),
                        getModItem(OpenComputers.ID, "item", 2, 25),
                        getModItem(OpenComputers.ID, "item", 4, 28),
                        getModItem(OpenComputers.ID, "item", 1, 2),
                        MaterialLibAPI.getStack(Materials.Electrum, Shapes.bolt, 8))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 71))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(12 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV / 2).addTo(circuitAssemblerRecipes);
        // component bus t3

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Board_Fiberglass_Advanced.get(1L),
                        getModItem(OpenComputers.ID, "item", 2, 26),
                        getModItem(OpenComputers.ID, "item", 8, 28),
                        getModItem(OpenComputers.ID, "item", 1, 38),
                        MaterialLibAPI.getStack(Materials.Diamond, Shapes.bolt, 16))
                .circuit(1).itemOutputs(getModItem(OpenComputers.ID, "item", 1, 72))
                .fluidInputs(SubstituteFluidStack.soldering(1 * HALF_INGOTS)).duration(12 * SECONDS + 10 * TICKS)
                .requireMods(OpenComputers).eut(TierEU.RECIPE_HV).addTo(circuitAssemblerRecipes);
    }
}
