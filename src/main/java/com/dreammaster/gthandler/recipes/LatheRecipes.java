package com.dreammaster.gthandler.recipes;

import static gregtech.api.recipe.RecipeMaps.latheRecipes;
import static gregtech.api.util.GTRecipeBuilder.MINUTES;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static gtPlusPlus.core.material.MaterialsElements.STANDALONE.CHRONOMATIC_GLASS;

import com.dreammaster.item.NHItemList;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.TierEU;

public final class LatheRecipes {

    private LatheRecipes() {}

    public static void load() {

        GTValues.RA.stdBuilder().itemInputs(CHRONOMATIC_GLASS.getPlate(1)).itemOutputs(NHItemList.ChromaticLens.get())
                .duration(60 * SECONDS).eut(TierEU.RECIPE_UHV).addTo(latheRecipes);

        GTValues.RA.stdBuilder().itemInputs(Materials.RadoxPolymer.getPlates(1))
                .itemOutputs(NHItemList.RadoxPolymerLens.get()).duration(1 * MINUTES + 30 * SECONDS)
                .eut(TierEU.RECIPE_UEV).addTo(latheRecipes);
    }
}
