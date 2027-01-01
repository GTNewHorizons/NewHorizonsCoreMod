package com.dreammaster.gthandler.recipes;

import static com.dreammaster.scripts.IngredientFactory.getModItem;
import static gregtech.api.enums.Mods.TwilightForest;
import static gregtech.api.recipe.RecipeMaps.electrolyzerRecipes;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static gregtech.api.util.GTRecipeBuilder.TICKS;

import com.ruling_0.materiallib.api.MaterialLibAPI;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.TierEU;
import gregtech.api.enums.materials.CellShapes;
import gregtech.api.enums.materials.FluidShapes;
import gregtech.api.enums.materials.Materials;
import gregtech.api.enums.materials.Shapes;
import gregtech.api.material.MaterialParts;
import gregtech.api.util.GTUtility;

public class ElectrolyzerRecipes implements Runnable {

    @Override
    public void run() {
        // Twilight Stuff
        if (TwilightForest.isModLoaded()) {

            GTValues.RA.stdBuilder()
                    .itemInputs(ItemList.Cell_Empty.get(1), getModItem(TwilightForest.ID, "tile.TFAuroraBrick", 1, 0))
                    .itemOutputs(
                            MaterialLibAPI.getStack(Materials.Stone, Shapes.dust, 1),
                            MaterialParts.requireCell(Materials.Helium, 1))
                    .fluidOutputs(MaterialLibAPI.findFluidStack(Materials.Helium3, FluidShapes.fluidGt, 100))
                    .duration(30 * SECONDS).eut(TierEU.RECIPE_HV).addTo(electrolyzerRecipes);

            GTValues.RA.stdBuilder()
                    .itemInputs(ItemList.Cell_Empty.get(1), getModItem(TwilightForest.ID, "tile.AuroraPillar", 1, 0))
                    .itemOutputs(
                            MaterialLibAPI.getStack(Materials.Stone, Shapes.dust, 1),
                            MaterialParts.requireCell(Materials.Helium, 1))
                    .fluidOutputs(MaterialLibAPI.findFluidStack(Materials.Helium3, FluidShapes.fluidGt, 200))
                    .duration(30 * SECONDS).eut(TierEU.RECIPE_HV).addTo(electrolyzerRecipes);

            GTValues.RA.stdBuilder()
                    .itemInputs(ItemList.Cell_Empty.get(1), getModItem(TwilightForest.ID, "tile.AuroraSlab", 2, 0))
                    .itemOutputs(
                            MaterialLibAPI.getStack(Materials.Stone, Shapes.dust, 1),
                            MaterialParts.requireCell(Materials.Helium, 1))
                    .fluidOutputs(MaterialLibAPI.findFluidStack(Materials.Helium3, FluidShapes.fluidGt, 50))
                    .duration(30 * SECONDS).eut(TierEU.RECIPE_HV).addTo(electrolyzerRecipes);

            GTValues.RA.stdBuilder()
                    .itemInputs(
                            ItemList.Cell_Empty.get(1),
                            getModItem(TwilightForest.ID, "tile.AuroraDoubleSlab", 1, 0))
                    .itemOutputs(
                            MaterialLibAPI.getStack(Materials.Stone, Shapes.dust, 1),
                            MaterialParts.requireCell(Materials.Helium, 1))
                    .fluidOutputs(MaterialLibAPI.findFluidStack(Materials.Helium3, FluidShapes.fluidGt, 100))
                    .duration(30 * SECONDS).eut(TierEU.RECIPE_HV).addTo(electrolyzerRecipes);
        }
        // Ore Processing related to alumina and silicon dioxide
        // Alumina

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5))
                .itemOutputs(MaterialLibAPI.getStack(Materials.Aluminium, Shapes.dust, 2))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 3000))
                .duration(5 * SECONDS).eut(TierEU.RECIPE_HV).addTo(electrolyzerRecipes);
        // Cryolite

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Cryolite, Shapes.dust, 10))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Sodium, Shapes.dust, 3),
                        MaterialLibAPI.getStack(Materials.Aluminium, Shapes.dust, 1))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Fluorine, FluidShapes.fluidGt, 6000))
                .duration(5 * SECONDS).eut(TierEU.RECIPE_HV).addTo(electrolyzerRecipes);
        // Magnesia

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Magnesia, Shapes.dust, 2))
                .itemOutputs(MaterialLibAPI.getStack(Materials.Magnesium, Shapes.dust, 1))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 1000))
                .duration(2 * SECONDS).eut(TierEU.RECIPE_LV).addTo(electrolyzerRecipes);
        // Brick Dust

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Brick, Shapes.dust, 17))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 12))
                .duration(54 * SECONDS + 12 * TICKS).eut(10).addTo(electrolyzerRecipes);
        // Jade

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Jade, Shapes.dust, 20))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Sodium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 12))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 1000))
                .duration(10 * SECONDS).eut(90).addTo(electrolyzerRecipes);
        // Almandine

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Almandine, Shapes.dust, 20))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Iron, Shapes.dust, 3),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 9))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 3000))
                .duration(5 * SECONDS).eut(TierEU.RECIPE_HV).addTo(electrolyzerRecipes);
        // Kaolinite

        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Kaolinite, Shapes.dust, 17), ItemList.Cell_Empty.get(2L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 6),
                        MaterialParts.requireCell(Materials.Oxygen, 2))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Hydrogen, FluidShapes.fluidGt, 4000))
                .duration(24 * SECONDS).eut(90).addTo(electrolyzerRecipes);
        // Kyanite

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Kyanite, Shapes.dust, 8))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 3))
                .duration(8 * SECONDS).eut(TierEU.RECIPE_MV / 2).addTo(electrolyzerRecipes);
        // Spodumene

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Spodumene, Shapes.dust, 20))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Lithium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 12))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 1000))
                .duration(9 * SECONDS).eut(90).addTo(electrolyzerRecipes);
        // BlueTopaz

        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.BlueTopaz, Shapes.dust, 13), ItemList.Cell_Empty.get(3L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 3),
                        MaterialParts.requireCell(Materials.Hydrogen, 2),
                        MaterialParts.requireCell(Materials.Oxygen, 1))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Fluorine, FluidShapes.fluidGt, 2000))
                .duration(10 * SECONDS + 8 * TICKS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);
        // Topaz

        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Topaz, Shapes.dust, 13), ItemList.Cell_Empty.get(3L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 3),
                        MaterialParts.requireCell(Materials.Hydrogen, 2),
                        MaterialParts.requireCell(Materials.Oxygen, 1))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Fluorine, FluidShapes.fluidGt, 2000))
                .duration(8 * SECONDS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);

        // Clay
        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Clay, Shapes.dust, 16))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Sodium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Lithium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 6))
                .fluidOutputs(GTUtility.getWater(2000L)).duration(8 * SECONDS).eut(TierEU.RECIPE_MV)
                .addTo(electrolyzerRecipes);
        // Emerald

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Emerald, Shapes.dust, 29))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Beryllium, Shapes.dust, 3),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 18))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 3000))
                .duration(26 * SECONDS + 2 * TICKS).eut(90).addTo(electrolyzerRecipes);
        // Grossular

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Grossular, Shapes.dust, 20))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Calcium, Shapes.dust, 3),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 9))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 3000))
                .duration(22 * SECONDS).eut(90).addTo(electrolyzerRecipes);
        // Pyrope

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Pyrope, Shapes.dust, 20))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Magnesia, Shapes.dust, 6),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 9))
                .duration(20 * SECONDS).eut(90).addTo(electrolyzerRecipes);
        // Ruby

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Ruby, Shapes.dust, 6))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Chrome, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5))
                .duration(7 * SECONDS + 4 * TICKS).eut(TierEU.RECIPE_MV / 2).addTo(electrolyzerRecipes);
        // Spessartine

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Spessartine, Shapes.dust, 20))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Manganese, Shapes.dust, 3),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 9))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 3000))
                .duration(22 * SECONDS).eut(90).addTo(electrolyzerRecipes);
        // Tanzanite

        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Tanzanite, Shapes.dust, 44), ItemList.Cell_Empty.get(5L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Calcium, Shapes.dust, 4),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 15),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 18),
                        MaterialParts.requireCell(Materials.Oxygen, 5))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Hydrogen, FluidShapes.fluidGt, 2000))
                .duration(14 * SECONDS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);
        // Potassium Feldspar

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.PotassiumFeldspar, Shapes.dust, 26))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Potassium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 18))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 1000))
                .duration(13 * SECONDS).eut(90).addTo(electrolyzerRecipes);
        // Biotite

        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Biotite, Shapes.dust, 44), ItemList.Cell_Empty.get(11L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Potassium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Magnesium, Shapes.dust, 6),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 15),
                        MaterialLibAPI.getStack(Materials.Silicon, Shapes.dust, 6),
                        MaterialParts.requireCell(Materials.Oxygen, 11))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Fluorine, FluidShapes.fluidGt, 4000))
                .duration(14 * SECONDS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);
        // Red Granite

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.GraniteRed, Shapes.dust, 6))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.PotassiumFeldspar, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5))
                .duration(6 * SECONDS).eut(TierEU.RECIPE_MV / 2).addTo(electrolyzerRecipes);
        // Pollucite

        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Pollucite, Shapes.dust, 22), ItemList.Cell_Empty.get(1L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Caesium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 5),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 12),
                        MaterialParts.requireCell(Materials.Oxygen, 1))
                .fluidOutputs(GTUtility.getWater(2000L)).duration(10 * SECONDS + 10 * TICKS).eut(TierEU.RECIPE_MV)
                .addTo(electrolyzerRecipes);
        // Lepidolite

        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Lepidolite, Shapes.dust, 20), ItemList.Cell_Empty.get(4L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Potassium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Lithium, Shapes.dust, 3),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 10),
                        MaterialParts.requireCell(Materials.Oxygen, 4))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Fluorine, FluidShapes.fluidGt, 2000))
                .duration(13 * SECONDS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);
        // Glauconite Sand

        GTValues.RA.stdBuilder()
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.GlauconiteSand, Shapes.dust, 21),
                        ItemList.Cell_Empty.get(6L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Potassium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Magnesium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 10),
                        MaterialParts.requireCell(Materials.Oxygen, 6))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Hydrogen, FluidShapes.fluidGt, 2000))
                .duration(18 * SECONDS + 18 * TICKS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);
        // Glauconite Dust

        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Glauconite, Shapes.dust, 21), ItemList.Cell_Empty.get(6L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Potassium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Magnesium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 10),
                        MaterialParts.requireCell(Materials.Oxygen, 6))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Hydrogen, FluidShapes.fluidGt, 2000))
                .duration(18 * SECONDS + 18 * TICKS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);

        // Chlorite
        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Chlorite, Shapes.dust, 18), ItemList.Cell_Empty.get(4L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Iron, Shapes.dust, 3),
                        MaterialLibAPI.getStack(Materials.Magnesium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 3),
                        MaterialLibAPI.getStack(Materials.Water, CellShapes.cell, 4))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 5000))
                .duration(18 * SECONDS + 18 * TICKS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);

        // Cordierite
        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Cordierite, Shapes.dust, 13))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Iron, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Magnesium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 5))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 5000))
                .duration(13 * SECONDS + 13 * TICKS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);

        // Staurolite
        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Staurolite, Shapes.dust, 32), ItemList.Cell_Empty.get(1L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Iron, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 20),
                        MaterialLibAPI.getStack(Materials.Aluminium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 4),
                        MaterialParts.requireCell(Materials.Hydrogen, 1))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 4000))
                .duration(32 * SECONDS + 32 * TICKS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);

        // Epidote
        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Epidote, Shapes.dust, 10), ItemList.Cell_Empty.get(1L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Calcium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminium, Shapes.dust, 3),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 3),
                        MaterialParts.requireCell(Materials.Hydrogen, 1))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 1000))
                .duration(10 * SECONDS + 10 * TICKS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);

        // Datolite
        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Datolite, Shapes.dust, 7), ItemList.Cell_Empty.get(1L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Calcium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Boron, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 1),
                        MaterialParts.requireCell(Materials.Hydrogen, 1))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 3000))
                .duration(7 * SECONDS + 7 * TICKS).eut(TierEU.RECIPE_EV).addTo(electrolyzerRecipes);

        // Plagioclase
        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Plagioclase, Shapes.dust, 14))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Calcium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Sodium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Aluminium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 9))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 2000))
                .duration(14 * SECONDS + 14 * TICKS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);

        // Vermiculite
        GTValues.RA.stdBuilder()
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Vermiculite, Shapes.dust, 29),
                        ItemList.Cell_Empty.get(8L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Iron, Shapes.dust, 3),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 10),
                        MaterialLibAPI.getStack(Materials.Silicon, Shapes.dust, 4),
                        MaterialParts.requireCell(Materials.Oxygen, 6),
                        MaterialParts.requireCell(Materials.Hydrogen, 2))
                .fluidOutputs(GTUtility.getWater(4000L)).duration(21 * SECONDS).eut(TierEU.RECIPE_MV)
                .addTo(electrolyzerRecipes);
        // Mica

        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Mica, Shapes.dust, 38), ItemList.Cell_Empty.get(11L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Potassium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 15),
                        MaterialLibAPI.getStack(Materials.Silicon, Shapes.dust, 6),
                        MaterialParts.requireCell(Materials.Oxygen, 11))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Fluorine, FluidShapes.fluidGt, 4000))
                .duration(13 * SECONDS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);
        // Alunite

        GTValues.RA.stdBuilder()
                .itemInputs(MaterialLibAPI.getStack(Materials.Alunite, Shapes.dust, 52), ItemList.Cell_Empty.get(11L))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Potassium, Shapes.dust, 2),
                        MaterialLibAPI.getStack(Materials.Aluminiumoxide, Shapes.dust, 15),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 12),
                        MaterialParts.requireCell(Materials.Oxygen, 11))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Hydrogen, FluidShapes.fluidGt, 12000))
                .duration(10 * SECONDS + 10 * TICKS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);
        // Zeolite

        GTValues.RA.stdBuilder()
                .itemInputs(
                        MaterialLibAPI.getStack(Materials.Zeolite, Shapes.dust, 64),
                        MaterialLibAPI.getStack(Materials.Zeolite, Shapes.dust, 49))
                .itemOutputs(
                        MaterialLibAPI.getStack(Materials.Sodium, Shapes.dust, 1),
                        MaterialLibAPI.getStack(Materials.Calcium, Shapes.dust, 4),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 64),
                        MaterialLibAPI.getStack(Materials.SiliconDioxide, Shapes.dust, 17),
                        MaterialLibAPI.getStack(Materials.Aluminium, Shapes.dust, 9))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.Oxygen, FluidShapes.fluidGt, 18000))
                .duration(47 * SECONDS + 4 * TICKS).eut(TierEU.RECIPE_MV).addTo(electrolyzerRecipes);

    }
}
