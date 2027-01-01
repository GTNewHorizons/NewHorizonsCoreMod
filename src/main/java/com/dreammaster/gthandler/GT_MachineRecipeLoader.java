package com.dreammaster.gthandler;

import com.dreammaster.gthandler.recipes.AlloySmelterRecipes;
import com.dreammaster.gthandler.recipes.ArcFurnaceRecipes;
import com.dreammaster.gthandler.recipes.AssemblerRecipes;
import com.dreammaster.gthandler.recipes.AssemblingLineRecipes;
import com.dreammaster.gthandler.recipes.AutoclaveRecipes;
import com.dreammaster.gthandler.recipes.BECRecipes;
import com.dreammaster.gthandler.recipes.BeamcraftingRecipes;
import com.dreammaster.gthandler.recipes.BendingMachineRecipes;
import com.dreammaster.gthandler.recipes.BlastFurnaceRecipes;
import com.dreammaster.gthandler.recipes.BrewingMachineRecipes;
import com.dreammaster.gthandler.recipes.CannerRecipes;
import com.dreammaster.gthandler.recipes.CentrifugeRecipes;
import com.dreammaster.gthandler.recipes.ChemicalBathRecipes;
import com.dreammaster.gthandler.recipes.ChemicalReactorRecipes;
import com.dreammaster.gthandler.recipes.CircuitAssemblerRecipes;
import com.dreammaster.gthandler.recipes.CompressorRecipes;
import com.dreammaster.gthandler.recipes.CrackingRecipes;
import com.dreammaster.gthandler.recipes.CuttingMachineRecipes;
import com.dreammaster.gthandler.recipes.DistillationRecipes;
import com.dreammaster.gthandler.recipes.ElectrolyzerRecipes;
import com.dreammaster.gthandler.recipes.ExtractorRecipes;
import com.dreammaster.gthandler.recipes.ExtruderRecipes;
import com.dreammaster.gthandler.recipes.FermenterRecipes;
import com.dreammaster.gthandler.recipes.FluidExtractorRecipes;
import com.dreammaster.gthandler.recipes.FluidHeaterRecipes;
import com.dreammaster.gthandler.recipes.FluidSolidifierRecipes;
import com.dreammaster.gthandler.recipes.ForgeHammerRecipes;
import com.dreammaster.gthandler.recipes.FormingPressRecipes;
import com.dreammaster.gthandler.recipes.ImplosionCompressorRecipes;
import com.dreammaster.gthandler.recipes.LaserEngraverRecipes;
import com.dreammaster.gthandler.recipes.LatheRecipes;
import com.dreammaster.gthandler.recipes.MaceratorRecipes;
import com.dreammaster.gthandler.recipes.MixerRecipes;
import com.dreammaster.gthandler.recipes.NeutroniumCompressorRecipes;
import com.dreammaster.gthandler.recipes.PolarizerRecipes;
import com.dreammaster.gthandler.recipes.PreciseAssemblerRecipes;
import com.dreammaster.gthandler.recipes.RecipeRemoval;
import com.dreammaster.gthandler.recipes.SifterRecipes;
import com.dreammaster.gthandler.recipes.SolarFactoryRecipes;
import com.dreammaster.gthandler.recipes.VacuumFreezerRecipes;
import com.dreammaster.gthandler.recipes.VacuumFurnaceRecipes;
import com.dreammaster.gthandler.recipes.WiremillRecipes;

public final class GT_MachineRecipeLoader {

    private GT_MachineRecipeLoader() {}

    public static void load() {
        RecipeRemoval.load();

        AlloySmelterRecipes.load();
        ArcFurnaceRecipes.load();
        AssemblerRecipes.load();
        AssemblingLineRecipes.load();
        AutoclaveRecipes.load();
        BECRecipes.load();
        BendingMachineRecipes.load();
        BlastFurnaceRecipes.load();
        BrewingMachineRecipes.load();
        CannerRecipes.load();
        CentrifugeRecipes.load();
        ChemicalBathRecipes.load();
        ChemicalReactorRecipes.load();
        CircuitAssemblerRecipes.load();
        CompressorRecipes.load();
        CuttingMachineRecipes.load();
        DistillationRecipes.load();
        ElectrolyzerRecipes.load();
        ExtractorRecipes.load();
        ExtruderRecipes.load();
        FermenterRecipes.load();
        FluidExtractorRecipes.load();
        FluidHeaterRecipes.load();
        FluidSolidifierRecipes.load();
        ForgeHammerRecipes.load();
        FormingPressRecipes.load();
        ImplosionCompressorRecipes.load();
        LaserEngraverRecipes.load();
        LatheRecipes.load();
        MaceratorRecipes.load();
        MixerRecipes.load();
        NeutroniumCompressorRecipes.load();
        SifterRecipes.load();
        SolarFactoryRecipes.load();
        VacuumFreezerRecipes.load();
        WiremillRecipes.load();
        CrackingRecipes.load();
        VacuumFurnaceRecipes.load();
        PolarizerRecipes.load();
        PreciseAssemblerRecipes.load();
        BeamcraftingRecipes.load();
    }

}
