package com.dreammaster.gthandler.recipes;

import static com.dreammaster.scripts.IngredientFactory.getModItem;
import static gregtech.api.enums.Mods.Automagy;
import static gregtech.api.enums.Mods.PamsHarvestCraft;
import static gregtech.api.recipe.RecipeMaps.fluidHeaterRecipes;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static net.minecraftforge.fluids.FluidRegistry.getFluidStack;

import com.ruling_0.materiallib.api.MaterialLibAPI;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.TierEU;
import gregtech.api.enums.materials.FluidShapes;
import gregtech.api.enums.materials.Materials;
import gregtech.api.util.GTModHandler;

public class FluidHeaterRecipes implements Runnable {

    @Override
    public void run() {

        GTValues.RA.stdBuilder().fluidInputs(GTModHandler.getSteam(3840))
                .fluidOutputs(MaterialLibAPI.getFluidStack(Materials.SuperheatedSteam, FluidShapes.fluidGas, 3840))
                .duration(5 * SECONDS).eut(TierEU.RECIPE_LuV).addTo(fluidHeaterRecipes);
        if (PamsHarvestCraft.isModLoaded()) {
            GTValues.RA.stdBuilder().fluidInputs(getFluidStack("milk", 250))
                    .itemOutputs(getModItem(PamsHarvestCraft.ID, "freshmilkItem", 1, 0)).duration(2 * SECONDS)
                    .eut(TierEU.RECIPE_ULV).addTo(fluidHeaterRecipes);
            if (Automagy.isModLoaded()) {
                GTValues.RA.stdBuilder().fluidInputs(getFluidStack("fluidmilk", 250))
                        .itemOutputs(getModItem(PamsHarvestCraft.ID, "freshmilkItem", 1, 0)).duration(2 * SECONDS)
                        .eut(TierEU.RECIPE_ULV).addTo(fluidHeaterRecipes);
            }
        }
    }
}
