package com.dreammaster.gthandler.recipes;

import static gregtech.api.recipe.RecipeMaps.fermentingRecipes;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import net.minecraftforge.fluids.FluidRegistry;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.TierEU;

public final class FermenterRecipes {

    private FermenterRecipes() {}

    public static void load() {
        GTValues.RA.stdBuilder().fluidInputs(FluidRegistry.getFluidStack("concrete", 1000))
                .fluidOutputs(Materials.Concrete.getMolten(1000)).duration(1 * SECONDS).eut(TierEU.RECIPE_LV / 2)
                .addTo(fermentingRecipes);

        GTValues.RA.stdBuilder().fluidInputs(Materials.Concrete.getMolten(1000))
                .fluidOutputs(Materials.ConstructionFoam.getFluid(1000)).duration(1 * SECONDS).eut(TierEU.RECIPE_LV / 2)
                .addTo(fermentingRecipes);

        GTValues.RA.stdBuilder().fluidInputs(Materials.ConstructionFoam.getFluid(1000))
                .fluidOutputs(FluidRegistry.getFluidStack("concrete", 1000)).duration(1 * SECONDS)
                .eut(TierEU.RECIPE_LV / 2).addTo(fermentingRecipes);

    }
}
