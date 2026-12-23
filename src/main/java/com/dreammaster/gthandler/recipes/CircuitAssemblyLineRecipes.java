package com.dreammaster.gthandler.recipes;

import static bartworks.API.recipe.BartWorksRecipeMaps.circuitAssemblyLineRecipes;
import static com.dreammaster.scripts.IngredientFactory.getModItem;
import static gregtech.api.enums.GTValues.RA;
import static gregtech.api.enums.Mods.Forestry;
import static gregtech.api.enums.Mods.IndustrialCraft2;
import static gregtech.api.enums.Mods.Railcraft;
import static gregtech.api.enums.Variants.AlteredPricing;
import static gregtech.api.util.GTRecipeBuilder.EIGHTH_INGOTS;
import static gregtech.api.util.GTRecipeBuilder.HALF_INGOTS;
import static gregtech.api.util.GTRecipeBuilder.INGOTS;
import static gregtech.api.util.GTRecipeBuilder.MINUTES;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static gregtech.api.util.GTRecipeBuilder.TICKS;

import com.dreammaster.item.NHItemList;
import com.ruling_0.materiallib.api.MaterialLibAPI;

import gregtech.api.enums.Circuits;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.TierEU;
import gregtech.api.enums.materials.FluidShapes;
import gregtech.api.enums.materials.Materials;
import gregtech.api.enums.materials.Shapes;
import gregtech.api.enums.materials.TEBlockShapes;
import gregtech.api.util.GTUtility;

public class CircuitAssemblyLineRecipes implements Runnable {

    public void run() {

        // ModLoader check because the Imprint is not set if Forestry is not loaded, preventing map creation in dev env
        // without forestry
        if (Forestry.isModLoaded()) {
            // Basic Circuit Board
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_CircuitBoards.get(1),
                            Circuits.ULV.get(32),
                            MaterialLibAPI.getStack(Materials.Iron, Shapes.foil, 32),
                            MaterialLibAPI.getStack(Materials.Iron, Shapes.screw, 64),
                            MaterialLibAPI.getStack(Materials.Iron, TEBlockShapes.wireGt04, 1))
                    .itemOutputs(getModItem(Forestry.ID, "chipsets", 16, 0))
                    .fluidInputs(
                            MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 4 * INGOTS))
                    .special(ItemList.CircuitImprint_BasicCircuitBoard.get(0)).eut(TierEU.RECIPE_LV)
                    .duration(2 * MINUTES).requireMods(Forestry).addTo(circuitAssemblyLineRecipes);

            // Enhanced Circuit Board
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_CircuitBoards.get(1),
                            Circuits.LV.get(32),
                            MaterialLibAPI.getStack(Materials.Bronze, Shapes.foil, 32),
                            MaterialLibAPI.getStack(Materials.Bronze, Shapes.screw, 64),
                            MaterialLibAPI.getStack(Materials.Bronze, Shapes.wireFine, 16))
                    .itemOutputs(getModItem(Forestry.ID, "chipsets", 16, 1))
                    .fluidInputs(
                            MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 4 * INGOTS))
                    .special(ItemList.CircuitImprint_EnhancedCircuitBoard.get(0)).eut(TierEU.RECIPE_LV)
                    .duration(2 * MINUTES).requireMods(Forestry).addTo(circuitAssemblyLineRecipes);

            // Refined Circuit Board
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_GoodCircuitBoards.get(1),
                            Circuits.MV.get(32),
                            MaterialLibAPI.getStack(Materials.Steel, Shapes.foil, 32),
                            MaterialLibAPI.getStack(Materials.Steel, Shapes.screw, 64),
                            MaterialLibAPI.getStack(Materials.Steel, TEBlockShapes.wireGt04, 1))
                    .itemOutputs(getModItem(Forestry.ID, "chipsets", 16, 2))
                    .fluidInputs(
                            MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 4 * INGOTS))
                    .special(ItemList.CircuitImprint_RefinedCircuitBoard.get(0)).eut(TierEU.RECIPE_LV)
                    .duration(2 * MINUTES).requireMods(Forestry).addTo(circuitAssemblyLineRecipes);

            // Intricate Circuit Board
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_GoodCircuitBoards.get(1),
                            Circuits.HV.get(32),
                            MaterialLibAPI.getStack(Materials.Electrum, Shapes.foil, 32),
                            MaterialLibAPI.getStack(Materials.Electrum, Shapes.screw, 64),
                            MaterialLibAPI.getStack(Materials.Electrum, TEBlockShapes.wireGt04, 1))
                    .itemOutputs(getModItem(Forestry.ID, "chipsets", 16, 3))
                    .fluidInputs(
                            MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 4 * INGOTS))
                    .special(ItemList.CircuitImprint_IntricateCircuitBoard.get(0)).eut(TierEU.RECIPE_LV)
                    .duration(2 * MINUTES).requireMods(Forestry).addTo(circuitAssemblyLineRecipes);
        }

        // ModLoader check because the Imprint is not set if Railcract is not loaded, preventing map creation in dev env
        // without Railcraft

        if (Railcraft.isModLoaded()) {
            // Controller Circuit
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_CircuitBoards.get(1),
                            Circuits.LV.get(16),
                            ItemList.Cover_Controller.get(16))
                    .itemOutputs(getModItem(Railcraft.ID, "part.circuit", 64, 0))
                    .fluidInputs(
                            MaterialLibAPI
                                    .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                    .special(ItemList.CircuitImprint_ControllerCircuit.get(0)).eut(TierEU.RECIPE_LV)
                    .duration(3 * MINUTES).requireMods(Railcraft).addTo(circuitAssemblyLineRecipes);

            // Receiver Circuit
            RA.stdBuilder()
                    .itemInputs(ItemList.Wrap_CircuitBoards.get(1), Circuits.LV.get(16), ItemList.Sensor_LV.get(16))
                    .itemOutputs(getModItem(Railcraft.ID, "part.circuit", 64, 1))
                    .fluidInputs(
                            MaterialLibAPI
                                    .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                    .special(ItemList.CircuitImprint_ReceiverCircuit.get(0)).eut(TierEU.RECIPE_LV).duration(3 * MINUTES)
                    .requireMods(Railcraft).addTo(circuitAssemblyLineRecipes);

            // Signal Circuit
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_CircuitBoards.get(1),
                            Circuits.LV.get(16),
                            getModItem(Railcraft.ID, "part.signal.lamp", 16))
                    .itemOutputs(getModItem(Railcraft.ID, "part.circuit", 64, 2))
                    .fluidInputs(
                            MaterialLibAPI
                                    .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                    .special(ItemList.CircuitImprint_SignalCircuit.get(0)).eut(TierEU.RECIPE_LV).duration(3 * MINUTES)
                    .requireMods(Railcraft).addTo(circuitAssemblyLineRecipes);

            // Controller Circuit
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_GoodCircuitBoards.get(1),
                            Circuits.MV.get(16),
                            ItemList.Cover_Controller.get(16))
                    .itemOutputs(GTUtility.copyAmountUnsafe(128, getModItem(Railcraft.ID, "part.circuit", 1, 0)))
                    .fluidInputs(
                            MaterialLibAPI
                                    .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                    .special(ItemList.CircuitImprint_ControllerCircuit.get(0)).eut(TierEU.RECIPE_LV)
                    .duration(4 * MINUTES).requireMods(Railcraft).addTo(circuitAssemblyLineRecipes);

            // Receiver Circuit
            RA.stdBuilder()
                    .itemInputs(ItemList.Wrap_GoodCircuitBoards.get(1), Circuits.MV.get(16), ItemList.Sensor_LV.get(16))
                    .itemOutputs(GTUtility.copyAmountUnsafe(128, getModItem(Railcraft.ID, "part.circuit", 1, 1)))
                    .fluidInputs(
                            MaterialLibAPI
                                    .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                    .special(ItemList.CircuitImprint_ReceiverCircuit.get(0)).eut(TierEU.RECIPE_LV).duration(4 * MINUTES)
                    .requireMods(Railcraft).addTo(circuitAssemblyLineRecipes);

            // Signal Circuit
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_GoodCircuitBoards.get(1),
                            Circuits.MV.get(16),
                            getModItem(Railcraft.ID, "part.signal.lamp", 16))
                    .itemOutputs(GTUtility.copyAmountUnsafe(128, getModItem(Railcraft.ID, "part.circuit", 1, 2)))
                    .fluidInputs(
                            MaterialLibAPI
                                    .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                    .special(ItemList.CircuitImprint_SignalCircuit.get(0)).eut(TierEU.RECIPE_LV).duration(4 * MINUTES)
                    .requireMods(Railcraft).addTo(circuitAssemblyLineRecipes);

            // Controller Circuit
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_AdvancedCircuitBoards.get(1),
                            Circuits.HV.get(16),
                            ItemList.Cover_Controller.get(16))
                    .itemOutputs(GTUtility.copyAmountUnsafe(256, getModItem(Railcraft.ID, "part.circuit", 1, 0)))
                    .fluidInputs(
                            MaterialLibAPI
                                    .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                    .special(ItemList.CircuitImprint_ControllerCircuit.get(0)).eut(TierEU.RECIPE_LV)
                    .duration(5 * MINUTES).requireMods(Railcraft).addTo(circuitAssemblyLineRecipes);

            // Receiver Circuit
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_AdvancedCircuitBoards.get(1),
                            Circuits.HV.get(16),
                            ItemList.Sensor_LV.get(16))
                    .itemOutputs(GTUtility.copyAmountUnsafe(256, getModItem(Railcraft.ID, "part.circuit", 1, 1)))
                    .fluidInputs(
                            MaterialLibAPI
                                    .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                    .special(ItemList.CircuitImprint_ReceiverCircuit.get(0)).eut(TierEU.RECIPE_LV).duration(5 * MINUTES)
                    .requireMods(Railcraft).addTo(circuitAssemblyLineRecipes);

            // Signal Circuit
            RA.stdBuilder()
                    .itemInputs(
                            ItemList.Wrap_AdvancedCircuitBoards.get(1),
                            Circuits.HV.get(16),
                            getModItem(Railcraft.ID, "part.signal.lamp", 16))
                    .itemOutputs(GTUtility.copyAmountUnsafe(256, getModItem(Railcraft.ID, "part.circuit", 1, 2)))
                    .fluidInputs(
                            MaterialLibAPI
                                    .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                    .special(ItemList.CircuitImprint_SignalCircuit.get(0)).eut(TierEU.RECIPE_LV).duration(5 * MINUTES)
                    .requireMods(Railcraft).addTo(circuitAssemblyLineRecipes);
        }

        // Good Electronic Circuit
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/good_electronic_circuit")
                .itemInputs(
                        ItemList.Wrap_GoodCircuitBoards.get(1),
                        getModItem(IndustrialCraft2.ID, "itemPartCircuit", 32, 0),
                        ItemList.Wrap_SMDDiodes.get(2),
                        MaterialLibAPI.getStack(Materials.Copper, TEBlockShapes.wireGt16, 2))
                .itemOutputs(ItemList.Circuit_Good.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_GoodElectronicCircuit.get(0)).eut(TierEU.RECIPE_LV)
                .duration(3 * MINUTES).requireMods(IndustrialCraft2).addTo(circuitAssemblyLineRecipes);

        // Integrated Logic Circuit
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/integrated_logic_circuit")
                .itemInputs(
                        ItemList.Wrap_CircuitBoards.get(1),
                        ItemList.Wrap_IntegratedLogicCircuits.get(1),
                        ItemList.Wrap_SMDResistors.get(2),
                        ItemList.Wrap_SMDDiodes.get(2),
                        MaterialLibAPI.getStack(Materials.Copper, TEBlockShapes.wireGt04, 2),
                        MaterialLibAPI.getStack(Materials.Tin, Shapes.bolt, 32))
                .itemOutputs(ItemList.Circuit_Basic.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_IntegratedLogicCircuit.get(0)).eut(TierEU.RECIPE_LV / 2)
                .duration(2 * MINUTES).addTo(circuitAssemblyLineRecipes);

        // Good Integrated Circuit
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/good_integrated_logic_circuit_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_GoodCircuitBoards.get(1),
                        ItemList.Circuit_Basic.get(32),
                        ItemList.Wrap_AdvancedSMDResistors.get(1),
                        ItemList.Wrap_AdvancedSMDDiodes.get(1),
                        MaterialLibAPI.getStack(Materials.Gold, TEBlockShapes.wireGt04, 4),
                        MaterialLibAPI.getStack(Materials.Silver, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_Integrated_Good.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_GoodIntegratedCircuit.get(0)).eut(24).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/good_integrated_logic_circuit_smd")
                .itemInputs(
                        ItemList.Wrap_GoodCircuitBoards.get(1),
                        ItemList.Circuit_Basic.get(32),
                        ItemList.Wrap_SMDResistors.get(4),
                        ItemList.Wrap_SMDDiodes.get(4),
                        MaterialLibAPI.getStack(Materials.Gold, TEBlockShapes.wireGt04, 4),
                        MaterialLibAPI.getStack(Materials.Silver, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_Integrated_Good.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_GoodIntegratedCircuit.get(0)).eut(24).duration(4 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Integrated Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/integrated_processor_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Wrap_CentralProcessingUnits.get(1),
                        ItemList.Wrap_AdvancedSMDResistors.get(1),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(1),
                        ItemList.Wrap_AdvancedSMDTransistors.get(1),
                        MaterialLibAPI.getStack(Materials.RedAlloy, TEBlockShapes.wireGt04, 4))
                .itemOutputs(ItemList.Circuit_Processor.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_IntegratedProcessor.get(0)).eut(TierEU.RECIPE_MV / 2)
                .duration(1 * MINUTES).addTo(circuitAssemblyLineRecipes);

        // Microprocessor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/microprocessor")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Wrap_CentralProcessingUnits.get(1),
                        ItemList.Wrap_SMDResistors.get(2),
                        ItemList.Wrap_SMDCapacitors.get(2),
                        ItemList.Wrap_SMDTransistors.get(2),
                        MaterialLibAPI.getStack(Materials.Copper, TEBlockShapes.wireGt04, 2))
                .itemOutputs(ItemList.Circuit_Microprocessor.get(32))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_Microprocessor.get(0)).eut(TierEU.RECIPE_MV / 2).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Integrated Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/integrated_processor_smd")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Wrap_CentralProcessingUnits.get(1),
                        ItemList.Wrap_SMDResistors.get(4),
                        ItemList.Wrap_SMDCapacitors.get(4),
                        ItemList.Wrap_SMDTransistors.get(4),
                        MaterialLibAPI.getStack(Materials.RedAlloy, TEBlockShapes.wireGt04, 4))
                .itemOutputs(ItemList.Circuit_Processor.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_IntegratedProcessor.get(0)).eut(TierEU.RECIPE_MV / 2)
                .duration(2 * MINUTES).addTo(circuitAssemblyLineRecipes);

        // Processor Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/processor_assembly_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Circuit_Processor.get(32),
                        ItemList.Wrap_AdvancedSMDInductors.get(1),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(2),
                        ItemList.Wrap_RandomAccessMemoryChips.get(4),
                        MaterialLibAPI.getStack(Materials.RedAlloy, TEBlockShapes.wireGt04, 8))
                .itemOutputs(ItemList.Circuit_Advanced.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_ProcessorAssembly.get(0)).eut(96).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // NAND Chip Array
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nand_chip_array_1")
                .itemInputs(
                        ItemList.Wrap_GoodCircuitBoards.get(1),
                        ItemList.Wrap_SimpleSOCs.get(1),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 16),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt04, 1))
                .itemOutputs(ItemList.NandChipArray.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * EIGHTH_INGOTS))
                .special(ItemList.CircuitImprint_NANDChipArray.get(0)).eut(TierEU.RECIPE_MV)
                .duration(1 * MINUTES + 30 * SECONDS).addTo(circuitAssemblyLineRecipes);

        // Workstation
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/workstation_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Circuit_Advanced.get(32),
                        ItemList.Wrap_AdvancedSMDDiodes.get(1),
                        ItemList.Wrap_RandomAccessMemoryChips.get(8),
                        MaterialLibAPI.getStack(Materials.Electrum, TEBlockShapes.wireGt04, 16),
                        MaterialLibAPI.getStack(Materials.BlueAlloy, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_Data.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_Workstation.get(0)).eut(TierEU.RECIPE_MV).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // NAND Chip Array
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nand_chip_array_0")
                .itemInputs(
                        ItemList.Wrap_GoodCircuitBoards.get(1),
                        ItemList.Wrap_SimpleSOCs.get(1),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 16),
                        MaterialLibAPI.getStack(Materials.Copper, TEBlockShapes.wireGt04, 1))
                .itemOutputs(ItemList.NandChipArray.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * EIGHTH_INGOTS))
                .special(ItemList.CircuitImprint_NANDChipArray.get(0)).eut(TierEU.RECIPE_MV).duration(3 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Processor Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/processor_assembly_smd")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Circuit_Processor.get(32),
                        ItemList.Wrap_SMDInductors.get(4),
                        ItemList.Wrap_SMDCapacitors.get(8),
                        ItemList.Wrap_RandomAccessMemoryChips.get(4),
                        MaterialLibAPI.getStack(Materials.RedAlloy, TEBlockShapes.wireGt04, 8))
                .itemOutputs(ItemList.Circuit_Advanced.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_ProcessorAssembly.get(0)).eut(TierEU.RECIPE_MV).duration(4 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Workstation
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/workstation_smd")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Circuit_Advanced.get(32),
                        ItemList.Wrap_SMDDiodes.get(4),
                        ItemList.Wrap_RandomAccessMemoryChips.get(8),
                        MaterialLibAPI.getStack(Materials.Electrum, TEBlockShapes.wireGt04, 16),
                        MaterialLibAPI.getStack(Materials.BlueAlloy, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_Data.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_Workstation.get(0)).eut(TierEU.RECIPE_MV).duration(4 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // NAND Chip Array
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nand_chip_array_3")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Wrap_SimpleSOCs.get(2),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 16),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt04, 1))
                .itemOutputs(ItemList.NandChipArray.get(32))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * EIGHTH_INGOTS))
                .special(ItemList.CircuitImprint_NANDChipArray.get(0)).eut(TierEU.RECIPE_HV)
                .duration(1 * MINUTES + 30 * SECONDS).addTo(circuitAssemblyLineRecipes);

        // NAND Chip Array
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nand_chip_array_2")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Wrap_SimpleSOCs.get(2),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 16),
                        MaterialLibAPI.getStack(Materials.Copper, TEBlockShapes.wireGt04, 1))
                .itemOutputs(ItemList.NandChipArray.get(32))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * EIGHTH_INGOTS))
                .special(ItemList.CircuitImprint_NANDChipArray.get(0)).eut(TierEU.RECIPE_HV).duration(3 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Mainframe
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/mainframe_smd_advanced")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 32),
                        ItemList.Circuit_Data.get(32),
                        ItemList.Wrap_AdvancedSMDInductors.get(3),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(4),
                        ItemList.Wrap_RandomAccessMemoryChips.get(16),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt16, 16))
                .itemOutputs(ItemList.Circuit_Elite.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 2 * INGOTS))
                .special(ItemList.CircuitImprint_Mainframe.get(0)).eut(TierEU.RECIPE_HV).duration(8 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Mainframe
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/mainframe_smd")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 32),
                        ItemList.Circuit_Data.get(32),
                        ItemList.Wrap_SMDInductors.get(12),
                        ItemList.Wrap_SMDCapacitors.get(24),
                        ItemList.Wrap_RandomAccessMemoryChips.get(16),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt16, 24))
                .itemOutputs(ItemList.Circuit_Elite.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 2 * INGOTS))
                .special(ItemList.CircuitImprint_Mainframe.get(0)).eut(TierEU.RECIPE_HV).duration(16 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Microprocessor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/microprocessor_soc")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Wrap_SoCs.get(1),
                        MaterialLibAPI.getStack(Materials.Copper, TEBlockShapes.wireGt04, 2),
                        MaterialLibAPI.getStack(Materials.Copper, Shapes.bolt, 32))
                .itemOutputs(ItemList.Circuit_Microprocessor.get(32))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_Microprocessor.get(0)).eut(600).duration(30 * SECONDS)
                .addTo(circuitAssemblyLineRecipes);

        // Nano Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nano_processor_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_AdvancedCircuitBoards.get(1),
                        ItemList.Wrap_NanocomponentCentralProcessingUnits.get(1),
                        ItemList.Wrap_AdvancedSMDResistors.get(2),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(2),
                        ItemList.Wrap_AdvancedSMDTransistors.get(2),
                        MaterialLibAPI.getStack(Materials.Electrum, TEBlockShapes.wireGt04, 8))
                .itemOutputs(ItemList.Circuit_Nanoprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_NanoProcessor.get(0)).eut(600).duration(1 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Nano Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nano_processor_smd")
                .itemInputs(
                        ItemList.Wrap_AdvancedCircuitBoards.get(1),
                        ItemList.Wrap_NanocomponentCentralProcessingUnits.get(1),
                        ItemList.Wrap_SMDResistors.get(8),
                        ItemList.Wrap_SMDCapacitors.get(8),
                        ItemList.Wrap_SMDTransistors.get(8),
                        MaterialLibAPI.getStack(Materials.Electrum, TEBlockShapes.wireGt04, 8))
                .itemOutputs(ItemList.Circuit_Nanoprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_NanoProcessor.get(0)).eut(600).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Nano Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nano_assembly_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_AdvancedCircuitBoards.get(1),
                        ItemList.Circuit_Nanoprocessor.get(32),
                        ItemList.Wrap_AdvancedSMDInductors.get(2),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(2),
                        ItemList.Wrap_RandomAccessMemoryChips.get(8),
                        MaterialLibAPI.getStack(Materials.Electrum, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Nanocomputer.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_NanoAssembly.get(0)).eut(600).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Nano Supercomputer
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nano_computer_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_AdvancedCircuitBoards.get(1),
                        ItemList.Circuit_Nanocomputer.get(32),
                        ItemList.Wrap_AdvancedSMDDiodes.get(2),
                        ItemList.Wrap_NORMemoryChips.get(4),
                        ItemList.Wrap_RandomAccessMemoryChips.get(16),
                        MaterialLibAPI.getStack(Materials.Electrum, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Elitenanocomputer.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_NanoSupercomputer.get(0)).eut(600).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Nano Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nano_assembly_smd")
                .itemInputs(
                        ItemList.Wrap_AdvancedCircuitBoards.get(1),
                        ItemList.Circuit_Nanoprocessor.get(32),
                        ItemList.Wrap_SMDInductors.get(8),
                        ItemList.Wrap_SMDCapacitors.get(8),
                        ItemList.Wrap_RandomAccessMemoryChips.get(8),
                        MaterialLibAPI.getStack(Materials.Electrum, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Nanocomputer.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_NanoAssembly.get(0)).eut(600).duration(4 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Nano Supercomputer
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nano_computer_smd")
                .itemInputs(
                        ItemList.Wrap_AdvancedCircuitBoards.get(1),
                        ItemList.Circuit_Nanocomputer.get(32),
                        ItemList.Wrap_SMDDiodes.get(8),
                        ItemList.Wrap_NORMemoryChips.get(4),
                        ItemList.Wrap_RandomAccessMemoryChips.get(16),
                        MaterialLibAPI.getStack(Materials.Electrum, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Elitenanocomputer.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_NanoSupercomputer.get(0)).eut(600).duration(4 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // NAND Chip Array
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nand_chip_array_5")
                .itemInputs(
                        ItemList.Wrap_AdvancedCircuitBoards.get(1),
                        ItemList.Wrap_SimpleSOCs.get(4),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 16),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt04, 1))
                .itemOutputs(ItemList.NandChipArray.get(64))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * EIGHTH_INGOTS))
                .special(ItemList.CircuitImprint_NANDChipArray.get(0)).eut(TierEU.RECIPE_EV)
                .duration(1 * MINUTES + 30 * SECONDS).addTo(circuitAssemblyLineRecipes);

        // NAND Chip Array
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nand_chip_array_4")
                .itemInputs(
                        ItemList.Wrap_AdvancedCircuitBoards.get(1),
                        ItemList.Wrap_SimpleSOCs.get(4),
                        MaterialLibAPI.getStack(Materials.RedAlloy, Shapes.bolt, 16),
                        MaterialLibAPI.getStack(Materials.Copper, TEBlockShapes.wireGt04, 1))
                .itemOutputs(ItemList.NandChipArray.get(64))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * EIGHTH_INGOTS))
                .special(ItemList.CircuitImprint_NANDChipArray.get(0)).eut(TierEU.RECIPE_EV).duration(3 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Nano Mainframe
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nano_mainframe_smd_advanced")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 32),
                        ItemList.Circuit_Elitenanocomputer.get(32),
                        ItemList.Wrap_AdvancedSMDInductors.get(4),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(8),
                        ItemList.Wrap_RandomAccessMemoryChips.get(16),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt16, 32))
                .itemOutputs(ItemList.Circuit_Master.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 2 * INGOTS))
                .special(ItemList.CircuitImprint_NanoMainframe.get(0)).eut(TierEU.RECIPE_EV).duration(8 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Nano Mainframe
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nano_mainframe_smd")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 32),
                        ItemList.Circuit_Elitenanocomputer.get(32),
                        ItemList.Wrap_SMDInductors.get(16),
                        ItemList.Wrap_SMDCapacitors.get(32),
                        ItemList.Wrap_RandomAccessMemoryChips.get(16),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt16, 32))
                .itemOutputs(ItemList.Circuit_Master.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 2 * INGOTS))
                .special(ItemList.CircuitImprint_NanoMainframe.get(0)).eut(TierEU.RECIPE_EV).duration(16 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Integrated Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/integrated_processor_soc")
                .itemInputs(
                        ItemList.Wrap_PlasticCircuitBoards2.get(1),
                        ItemList.Wrap_SoCs.get(1),
                        MaterialLibAPI.getStack(Materials.RedAlloy, TEBlockShapes.wireGt04, 4),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_Processor.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_IntegratedProcessor.get(0)).eut(2400).duration(30 * SECONDS)
                .addTo(circuitAssemblyLineRecipes);

        // Quantum Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/quantum_processor_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_MoreAdvancedCircuitBoards.get(1),
                        ItemList.Wrap_QBitProcessingUnits.get(1),
                        ItemList.Wrap_NanocomponentCentralProcessingUnits.get(1),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(3),
                        ItemList.Wrap_AdvancedSMDTransistors.get(3),
                        MaterialLibAPI.getStack(Materials.Platinum, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Quantumprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_QuantumProcessor.get(0)).eut(2400).duration(1 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Quantum Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/quantum_processor_smd")
                .itemInputs(
                        ItemList.Wrap_MoreAdvancedCircuitBoards.get(1),
                        ItemList.Wrap_QBitProcessingUnits.get(1),
                        ItemList.Wrap_NanocomponentCentralProcessingUnits.get(1),
                        ItemList.Wrap_SMDCapacitors.get(12),
                        ItemList.Wrap_SMDTransistors.get(12),
                        MaterialLibAPI.getStack(Materials.Platinum, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Quantumprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI
                                .getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_QuantumProcessor.get(0)).eut(2400).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Quantum Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/quantum_assembly_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_MoreAdvancedCircuitBoards.get(1),
                        ItemList.Circuit_Quantumprocessor.get(32),
                        ItemList.Wrap_AdvancedSMDInductors.get(3),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(4),
                        ItemList.Wrap_RandomAccessMemoryChips.get(4),
                        MaterialLibAPI.getStack(Materials.Platinum, TEBlockShapes.wireGt04, 24))
                .itemOutputs(ItemList.Circuit_Quantumcomputer.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_QuantumAssembly.get(1)).eut(2400).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Quantum Supercomputer
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/quantum_computer_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_MoreAdvancedCircuitBoards.get(1),
                        ItemList.Circuit_Quantumcomputer.get(32),
                        ItemList.Wrap_AdvancedSMDDiodes.get(2),
                        ItemList.Wrap_NORMemoryChips.get(4),
                        ItemList.Wrap_RandomAccessMemoryChips.get(16),
                        MaterialLibAPI.getStack(Materials.Platinum, TEBlockShapes.wireGt04, 48))
                .itemOutputs(ItemList.Circuit_Masterquantumcomputer.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_QuantumSupercomputer.get(1)).eut(2400).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Quantum Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/quantum_assembly_smd")
                .itemInputs(
                        ItemList.Wrap_MoreAdvancedCircuitBoards.get(1),
                        ItemList.Circuit_Quantumprocessor.get(32),
                        ItemList.Wrap_SMDInductors.get(12),
                        ItemList.Wrap_SMDCapacitors.get(16),
                        ItemList.Wrap_RandomAccessMemoryChips.get(4),
                        MaterialLibAPI.getStack(Materials.Platinum, TEBlockShapes.wireGt04, 24))
                .itemOutputs(ItemList.Circuit_Quantumcomputer.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_QuantumAssembly.get(1)).eut(2400).duration(4 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Quantum Supercomputer
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/quantum_computer_smd")
                .itemInputs(
                        ItemList.Wrap_MoreAdvancedCircuitBoards.get(1),
                        ItemList.Circuit_Quantumcomputer.get(32),
                        ItemList.Wrap_SMDDiodes.get(8),
                        ItemList.Wrap_NORMemoryChips.get(4),
                        ItemList.Wrap_RandomAccessMemoryChips.get(16),
                        MaterialLibAPI.getStack(Materials.Platinum, TEBlockShapes.wireGt04, 48))
                .itemOutputs(ItemList.Circuit_Masterquantumcomputer.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_QuantumSupercomputer.get(1)).eut(2400).duration(4 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Quantum Mainframe
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/quantum_mainframe_smd_advanced")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 32),
                        ItemList.Circuit_Masterquantumcomputer.get(32),
                        ItemList.Wrap_AdvancedSMDInductors.get(6),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(12),
                        ItemList.Wrap_RandomAccessMemoryChips.get(24),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt16, 48))
                .itemOutputs(ItemList.Circuit_Quantummainframe.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 2 * INGOTS))
                .special(ItemList.CircuitImprint_QuantumMainframe.get(0)).eut(TierEU.RECIPE_IV).duration(8 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Quantum Mainframe
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/quantum_mainframe_smd")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 32),
                        ItemList.Circuit_Masterquantumcomputer.get(32),
                        ItemList.Wrap_SMDInductors.get(24),
                        ItemList.Wrap_SMDCapacitors.get(48),
                        ItemList.Wrap_RandomAccessMemoryChips.get(24),
                        MaterialLibAPI.getStack(Materials.AnnealedCopper, TEBlockShapes.wireGt16, 48))
                .itemOutputs(ItemList.Circuit_Quantummainframe.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.SolderingAlloy, FluidShapes.fluidMolten, 2 * INGOTS))
                .special(ItemList.CircuitImprint_QuantumMainframe.get(0)).eut(TierEU.RECIPE_IV).duration(16 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Nano Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/nano_processor_soc")
                .itemInputs(
                        ItemList.Wrap_AdvancedCircuitBoards.get(1),
                        ItemList.Wrap_ASoCs.get(1),
                        MaterialLibAPI.getStack(Materials.Electrum, TEBlockShapes.wireGt04, 8),
                        MaterialLibAPI.getStack(Materials.Platinum, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_Nanoprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_NanoProcessor.get(0)).eut(9600).duration(30 * SECONDS)
                .addTo(circuitAssemblyLineRecipes);

        // Continuer a la page 27

        // Crystal Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/crystal_processor")
                .itemInputs(
                        ItemList.Wrap_EliteCircuitBoards.get(1),
                        ItemList.Wrap_CrystalProcessingUnits.get(1),
                        ItemList.Wrap_NanocomponentCentralProcessingUnits.get(2),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(6),
                        ItemList.Wrap_AdvancedSMDTransistors.get(6),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, TEBlockShapes.wireGt04, 8))
                .itemOutputs(ItemList.Circuit_Crystalprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_CrystalProcessor.get(0)).eut(9600).duration(1 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Crystal Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/crystal_assembly")
                .itemInputs(
                        ItemList.Wrap_EliteCircuitBoards.get(1),
                        ItemList.Circuit_Crystalprocessor.get(32),
                        ItemList.Wrap_AdvancedSMDInductors.get(6),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(8),
                        ItemList.Wrap_RandomAccessMemoryChips.get(24),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Crystalcomputer.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_CrystalAssembly.get(0)).eut(9600).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Crystal Supercomputer
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/crystal_computer")
                .itemInputs(
                        ItemList.Wrap_EliteCircuitBoards.get(1),
                        ItemList.Circuit_Crystalcomputer.get(32),
                        ItemList.Wrap_RandomAccessMemoryChips.get(4),
                        ItemList.Wrap_NORMemoryChips.get(32),
                        ItemList.Wrap_NANDMemoryChips.get(64),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, TEBlockShapes.wireGt04, 32))
                .itemOutputs(ItemList.Circuit_Ultimatecrystalcomputer.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_CrystalSupercomputer.get(0)).eut(9_600).duration(4 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Crystal Mainframe
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/crystal_mainframe")
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Aluminium, TEBlockShapes.frameGt, 32),
                        ItemList.Circuit_Ultimatecrystalcomputer.get(32),
                        ItemList.Wrap_AdvancedSMDInductors.get(8),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(16),
                        ItemList.Wrap_RandomAccessMemoryChips.get(32),
                        MaterialLibAPI.getStack(Materials.SuperconductorLuV, TEBlockShapes.wireGt16, 16))
                .itemOutputs(ItemList.Circuit_Crystalmainframe.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 2 * INGOTS))
                .special(ItemList.CircuitImprint_CrystalMainframe.get(0)).eut(TierEU.RECIPE_LuV).duration(8 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Quantum Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/quantum_processor_soc")
                .itemInputs(
                        ItemList.Wrap_MoreAdvancedCircuitBoards.get(1),
                        ItemList.Wrap_ASoCs.get(1),
                        MaterialLibAPI.getStack(Materials.Platinum, TEBlockShapes.wireGt04, 16),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_Quantumprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_QuantumProcessor.get(0)).eut(38_400).duration(30 * SECONDS)
                .addTo(circuitAssemblyLineRecipes);

        // Wetware Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/wetware_processor_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_NeuroProcessingUnits.get(1),
                        ItemList.Wrap_CrystalProcessingUnits.get(1),
                        ItemList.Wrap_NanocomponentCentralProcessingUnits.get(1),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(8),
                        ItemList.Wrap_AdvancedSMDTransistors.get(8),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, TEBlockShapes.wireGt04, 8))
                .itemOutputs(ItemList.Circuit_Neuroprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_WetwareProcessor.get(0)).eut(38_400).duration(2 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Wetware Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/wetware_assembly_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_ExtremeWetwareLifesupportCircuitBoards.get(1),
                        ItemList.Circuit_Neuroprocessor.get(32),
                        ItemList.Wrap_AdvancedSMDInductors.get(8),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(12),
                        ItemList.Wrap_RandomAccessMemoryChips.get(24),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Wetwarecomputer.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_WetwareAssembly.get(0)).eut(38_400).duration(3 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Wetware Supercomputer
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/wetware_computer_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_ExtremeWetwareLifesupportCircuitBoards.get(2),
                        ItemList.Circuit_Wetwarecomputer.get(32),
                        ItemList.Wrap_AdvancedSMDDiodes.get(8),
                        ItemList.Wrap_NORMemoryChips.get(16),
                        ItemList.Wrap_RandomAccessMemoryChips.get(64),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, TEBlockShapes.wireGt04, 24))
                .itemOutputs(ItemList.Circuit_Wetwaresupercomputer.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_WetwareSupercomputer.get(0)).eut(38_400).duration(6 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Wetware Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/wetware_processor_smd_optical")
                .itemInputs(
                        ItemList.Wrap_NeuroProcessingUnits.get(1),
                        ItemList.Wrap_CrystalProcessingUnits.get(1),
                        ItemList.Wrap_NanocomponentCentralProcessingUnits.get(1),
                        ItemList.Wrap_OpticalSMDCapacitors.get(2),
                        ItemList.Wrap_OpticalSMDTransistors.get(2),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, TEBlockShapes.wireGt04, 8))
                .itemOutputs(ItemList.Circuit_Neuroprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_WetwareProcessor.get(0)).eut(153_600).duration(15 * SECONDS)
                .addTo(circuitAssemblyLineRecipes);

        // Wetware Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/wetware_assembly_smd_optical")
                .itemInputs(
                        ItemList.Wrap_ExtremeWetwareLifesupportCircuitBoards.get(1),
                        ItemList.Circuit_Neuroprocessor.get(32),
                        ItemList.Wrap_OpticalSMDInductors.get(2),
                        ItemList.Wrap_OpticalSMDCapacitors.get(3),
                        ItemList.Wrap_RandomAccessMemoryChips.get(24),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Wetwarecomputer.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_WetwareAssembly.get(0)).eut(153_600).duration(22 * SECONDS + 4 * TICKS)
                .addTo(circuitAssemblyLineRecipes);

        // Crystal Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/crystal_processor_soc")
                .itemInputs(
                        ItemList.Wrap_EliteCircuitBoards.get(1),
                        ItemList.Wrap_CrystalSoCs.get(1),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, TEBlockShapes.wireGt04, 8),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_Crystalprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_CrystalProcessor.get(0)).eut(153_600).duration(30 * SECONDS)
                .addTo(circuitAssemblyLineRecipes);

        // Wetware Supercomputer
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/wetware_computer_smd_optical")
                .itemInputs(
                        ItemList.Wrap_ExtremeWetwareLifesupportCircuitBoards.get(2),
                        ItemList.Circuit_Wetwarecomputer.get(32),
                        ItemList.Wrap_OpticalSMDDiodes.get(2),
                        ItemList.Wrap_NORMemoryChips.get(16),
                        ItemList.Wrap_RandomAccessMemoryChips.get(64),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, TEBlockShapes.wireGt04, 24))
                .itemOutputs(ItemList.Circuit_Wetwaresupercomputer.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_WetwareSupercomputer.get(0)).eut(153_600).duration(45 * SECONDS)
                .addTo(circuitAssemblyLineRecipes);

        // Bioware Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/bio_processor_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_BioProcessingUnits.get(1),
                        ItemList.Wrap_RawAdvancedCrystalChips.get(1),
                        ItemList.Wrap_NanocomponentCentralProcessingUnits.get(2),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(12),
                        ItemList.Wrap_AdvancedSMDTransistors.get(12),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Bioprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_BiowareProcessor.get(0)).eut(153_600).duration(3 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Bioware Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/bio_assembly_smd_advanced")
                .itemInputs(
                        ItemList.Wrap_UltraBioMutatedCircuitBoards.get(1),
                        ItemList.Circuit_Bioprocessor.get(32),
                        ItemList.Wrap_AdvancedSMDInductors.get(12),
                        ItemList.Wrap_AdvancedSMDCapacitors.get(16),
                        ItemList.Wrap_RandomAccessMemoryChips.get(32),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, TEBlockShapes.wireGt04, 24))
                .itemOutputs(ItemList.Circuit_Biowarecomputer.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_BiowareAssembly.get(0)).eut(153_600).duration(4 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Bioware Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/bio_processor_smd_optical")
                .itemInputs(
                        ItemList.Wrap_BioProcessingUnits.get(1),
                        ItemList.Wrap_RawAdvancedCrystalChips.get(1),
                        ItemList.Wrap_NanocomponentCentralProcessingUnits.get(2),
                        ItemList.Wrap_OpticalSMDCapacitors.get(3),
                        ItemList.Wrap_OpticalSMDTransistors.get(3),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, TEBlockShapes.wireGt04, 16))
                .itemOutputs(ItemList.Circuit_Bioprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * HALF_INGOTS))
                .special(ItemList.CircuitImprint_BiowareProcessor.get(0)).eut(614_400)
                .duration(22 * SECONDS + 4 * TICKS).addTo(circuitAssemblyLineRecipes);

        // Wetware Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/wetware_processor_soc")
                .itemInputs(
                        ItemList.Wrap_ExtremeWetwareLifesupportCircuitBoards.get(1),
                        ItemList.Wrap_LivingCrystalChips.get(1),
                        MaterialLibAPI.getStack(Materials.YttriumBariumCuprate, TEBlockShapes.wireGt04, 8),
                        MaterialLibAPI.getStack(Materials.CosmicNeutronium, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_Neuroprocessor.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_WetwareProcessor.get(0)).eut(614_400).duration(30 * SECONDS)
                .addTo(circuitAssemblyLineRecipes);

        // Bioware Assembly
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/bio_assembly_smd_optical")
                .itemInputs(
                        ItemList.Wrap_UltraBioMutatedCircuitBoards.get(1),
                        ItemList.Circuit_Bioprocessor.get(32),
                        ItemList.Wrap_OpticalSMDInductors.get(3),
                        ItemList.Wrap_OpticalSMDCapacitors.get(4),
                        ItemList.Wrap_RandomAccessMemoryChips.get(32),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, TEBlockShapes.wireGt04, 24))
                .itemOutputs(ItemList.Circuit_Biowarecomputer.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 1 * INGOTS))
                .special(ItemList.CircuitImprint_BiowareAssembly.get(0)).eut(614_400).duration(30 * SECONDS)
                .addTo(circuitAssemblyLineRecipes);

        // Optical Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/optical_processor")
                .itemInputs(
                        ItemList.Wrap_OpticallyPerfectedCPUs.get(1),
                        ItemList.Wrap_OpticallyCompatibleMemories.get(2),
                        ItemList.Wrap_OpticalSMDCapacitors.get(16),
                        ItemList.Wrap_OpticalSMDDiodes.get(16),
                        tectech.thing.CustomItemList.DATApipe.get(64),
                        MaterialLibAPI.getStack(Materials.EnrichedHolmium, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_OpticalProcessor.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.MutatedLivingSolder, FluidShapes.fluidGt, 2 * INGOTS))
                .special(ItemList.CircuitImprint_OpticalProcessor.get(0)).eut(614_400).duration(4 * MINUTES)
                .addTo(circuitAssemblyLineRecipes);

        // Bioware Processor
        RA.stdBuilder().modifiedByVariant(AlteredPricing).recipeID("CAL/bio_processor_soc")
                .itemInputs(
                        ItemList.Wrap_UltraBioMutatedCircuitBoards.get(1),
                        ItemList.Wrap_LivingBioChips.get(1),
                        MaterialLibAPI.getStack(Materials.NiobiumTitanium, TEBlockShapes.wireGt04, 16),
                        MaterialLibAPI.getStack(Materials.ChromaticGlass, Shapes.bolt, 64))
                .itemOutputs(ItemList.Circuit_Bioprocessor.get(16))
                .fluidInputs(
                        MaterialLibAPI.getFluidStack(Materials.MutatedLivingSolder, FluidShapes.fluidGt, 1 * INGOTS))
                .special(ItemList.CircuitImprint_BiowareProcessor.get(0)).eut(2_457_600).duration(45 * SECONDS)
                .addTo(circuitAssemblyLineRecipes);

        // High Energy Flow Circuit
        RA.stdBuilder()
                .itemInputs(
                        ItemList.Wrap_EliteCircuitBoards.get(1),
                        Circuits.ZPM.get(32),
                        ItemList.Wrap_UltraHighPowerICs.get(4),
                        ItemList.Wrap_QBitProcessingUnits.get(2),
                        ItemList.Wrap_NanocomponentCentralProcessingUnits.get(2),
                        MaterialLibAPI.getStack(Materials.SuperconductorZPM, TEBlockShapes.wireGt16, 64))
                .itemOutputs(NHItemList.HighEnergyFlowCircuit.get(16))
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Indalloy140, FluidShapes.fluidMolten, 2 * INGOTS))
                .special(ItemList.CircuitImprint_HighEnergyFlowCircuit.get(0)).eut(TierEU.RECIPE_IV)
                .duration(24 * MINUTES).addTo(circuitAssemblyLineRecipes);
    }
}
