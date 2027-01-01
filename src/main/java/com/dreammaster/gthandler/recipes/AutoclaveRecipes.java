package com.dreammaster.gthandler.recipes;

import static com.dreammaster.scripts.IngredientFactory.getModItem;
import static gregtech.api.enums.Mods.EnderZoo;
import static gregtech.api.enums.Mods.GalacticraftMars;
import static gregtech.api.enums.Mods.Gendustry;
import static gregtech.api.recipe.RecipeEnvironment.CLEANROOM;
import static gregtech.api.recipe.RecipeEnvironment.LOW_GRAVITY;
import static gregtech.api.recipe.RecipeMaps.autoclaveRecipes;
import static gregtech.api.util.GTRecipeBuilder.MINUTES;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;

import com.dreammaster.item.NHItemList;
import com.ruling_0.materiallib.api.MaterialLibAPI;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.TierEU;
import gregtech.api.enums.materials.FluidShapes;
import gregtech.api.enums.materials.Materials;
import gregtech.api.enums.materials.Shapes;
import gregtech.api.util.GTModHandler;
import gregtech.api.util.GTUtility;

public class AutoclaveRecipes implements Runnable {

    @Override
    public void run() {
        spaceRecipes();

        GTValues.RA.stdBuilder().itemInputs(NHItemList.LapotronDust.get(30))
                .itemOutputs(NHItemList.RawLapotronCrystal.get()).outputChances(10000)
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.EnergeticAlloy, FluidShapes.fluidMolten, 576))
                .duration(2 * MINUTES).eut(TierEU.RECIPE_HV).addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(NHItemList.LapotronDust.get(30))
                .itemOutputs(NHItemList.RawLapotronCrystal.get()).outputChances(10000)
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.VibrantAlloy, FluidShapes.fluidMolten, 288))
                .duration(60 * SECONDS).eut(TierEU.RECIPE_HV).addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(getModItem(EnderZoo.ID, "enderFragment", 4, 0)).circuit(1)
                .itemOutputs(new ItemStack(Items.ender_pearl, 1, 0)).outputChances(8000)
                .fluidInputs(GTUtility.getWater(100)).duration(60 * SECONDS).eut(TierEU.RECIPE_LV)
                .addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(getModItem(EnderZoo.ID, "enderFragment", 4, 0)).circuit(2)
                .itemOutputs(new ItemStack(Items.ender_pearl, 1, 0)).outputChances(9000)
                .fluidInputs(GTModHandler.getDistilledWater(50L)).duration(45 * SECONDS).eut(TierEU.RECIPE_LV)
                .addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(getModItem(EnderZoo.ID, "enderFragment", 4, 0)).circuit(3)
                .itemOutputs(new ItemStack(Items.ender_pearl, 1, 0)).outputChances(10000)
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Void, FluidShapes.fluidMolten, 18))
                .duration(30 * SECONDS).eut(TierEU.RECIPE_LV).addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.EnderPearl, Shapes.dust, 1)).circuit(1)
                .itemOutputs(new ItemStack(Items.ender_pearl, 1, 0)).outputChances(8000)
                .fluidInputs(GTUtility.getWater(100)).duration(1 * MINUTES + 15 * SECONDS).eut(TierEU.RECIPE_LV)
                .addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.EnderPearl, Shapes.dust, 1)).circuit(2)
                .itemOutputs(new ItemStack(Items.ender_pearl, 1, 0)).outputChances(9000)
                .fluidInputs(GTModHandler.getDistilledWater(75L)).duration(60 * SECONDS).eut(TierEU.RECIPE_LV)
                .addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.EnderPearl, Shapes.dust, 1)).circuit(3)
                .itemOutputs(new ItemStack(Items.ender_pearl, 1, 0)).outputChances(10000)
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Void, FluidShapes.fluidMolten, 36))
                .duration(45 * SECONDS).eut(TierEU.RECIPE_LV).addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(ItemList.Circuit_Parts_RawCrystalParts.get(1L))
                .itemOutputs(ItemList.Circuit_Parts_RawCrystalChip.get(1L)).outputChances(10000)
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Europium, FluidShapes.fluidMolten, 16))
                .duration(10 * MINUTES).eut(TierEU.RECIPE_HV).addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.GalliumArsenide, Shapes.dust, 2))
                .itemOutputs(ItemList.GalliumArsenideCrystal.get(1L)).outputChances(8000)
                .fluidInputs(GTUtility.getWater(200L)).duration(20 * SECONDS).eut(TierEU.RECIPE_HV)
                .addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.GalliumArsenide, Shapes.dust, 2))
                .itemOutputs(ItemList.GalliumArsenideCrystal.get(1L)).outputChances(10000)
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Void, FluidShapes.fluidMolten, 36))
                .duration(20 * SECONDS).eut(TierEU.RECIPE_HV).addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.GalliumArsenide, Shapes.dust, 2))
                .itemOutputs(ItemList.GalliumArsenideCrystal.get(1L)).outputChances(9000)
                .fluidInputs(GTModHandler.getDistilledWater(100L)).duration(20 * SECONDS).eut(TierEU.RECIPE_HV)
                .addTo(autoclaveRecipes);

        if (GalacticraftMars.isModLoaded()) {

            GTValues.RA.stdBuilder().itemInputs(ItemList.Circuit_Parts_RawCrystalParts.get(1L))
                    .itemOutputs(ItemList.Circuit_Parts_RawCrystalChip.get(1L)).outputChances(6000)
                    .fluidInputs(FluidRegistry.getFluidStack("bacterialsludge", 250)).duration(10 * MINUTES)
                    .eut(TierEU.RECIPE_HV).addTo(autoclaveRecipes);

        }
        if (Gendustry.isModLoaded()) {
            GTValues.RA.stdBuilder().itemInputs(ItemList.Circuit_Parts_RawCrystalParts.get(1L))
                    .itemOutputs(ItemList.Circuit_Parts_RawCrystalChip.get(1L)).outputChances(8000)
                    .fluidInputs(FluidRegistry.getFluidStack("mutagen", 250)).duration(10 * MINUTES)
                    .eut(TierEU.RECIPE_HV).addTo(autoclaveRecipes);

        }

        GTValues.RA.stdBuilder()
                .itemInputs(
                        ItemList.Circuit_Silicon_Wafer6.get(1L),
                        MaterialLibAPI.getStack(Materials.Hypogen, Shapes.dust, 1))
                .itemOutputs(ItemList.Circuit_Wafer_Bioware.get(1L)).outputChances(10000)
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.BioMediumSterilized, FluidShapes.fluidGt, 8_000))
                .duration(15 * SECONDS).eut(TierEU.RECIPE_UHV).addTo(autoclaveRecipes);

    }

    public static void spaceRecipes() {

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Emerald, Shapes.gemExquisite, 1))
                .itemOutputs(ItemList.Circuit_Parts_RawCrystalChip.get(1L)).outputChances(1000)
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Europium, FluidShapes.fluidMolten, 16))
                .requiresEnvironment(CLEANROOM, LOW_GRAVITY).duration(10 * MINUTES).eut(320).addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Olivine, Shapes.gemExquisite, 1))
                .itemOutputs(ItemList.Circuit_Parts_RawCrystalChip.get(1L)).outputChances(1000)
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Europium, FluidShapes.fluidMolten, 16))
                .requiresEnvironment(CLEANROOM, LOW_GRAVITY).duration(10 * MINUTES).eut(320).addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Emerald, Shapes.gemExquisite, 12))
                .itemOutputs(ItemList.Tool_DataOrb.get(1L)).outputChances(10000)
                .fluidInputs(MaterialLibAPI.findFluidStack(Materials.UUMatter, FluidShapes.fluidGt, (int) 250L))
                .requiresEnvironment(CLEANROOM, LOW_GRAVITY).duration(10 * MINUTES).eut(TierEU.RECIPE_EV)
                .addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(MaterialLibAPI.getStack(Materials.Olivine, Shapes.gemExquisite, 12))
                .itemOutputs(ItemList.Tool_DataOrb.get(1L)).outputChances(10000)
                .fluidInputs(MaterialLibAPI.findFluidStack(Materials.UUMatter, FluidShapes.fluidGt, (int) 250L))
                .requiresEnvironment(CLEANROOM, LOW_GRAVITY).duration(10 * MINUTES).eut(TierEU.RECIPE_EV)
                .addTo(autoclaveRecipes);

        GTValues.RA.stdBuilder().itemInputs(NHItemList.StargateDustAncients.get().splitStack(64))
                .itemOutputs(NHItemList.StargateCrystalAncients.get()).outputChances(10000)
                .fluidInputs(MaterialLibAPI.getFluidStack(Materials.Silver, FluidShapes.fluidPlasma, 8000))
                .requiresEnvironment(CLEANROOM, LOW_GRAVITY).duration(3 * MINUTES).eut(TierEU.RECIPE_ZPM)
                .addTo(autoclaveRecipes);
    }
}
