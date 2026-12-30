package com.dreammaster.gthandler;

import static gregtech.api.enums.Mods.*;

import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;

import com.dreammaster.item.NHItemList;
import com.dreammaster.modfixes.biomesoplenty.BlockHarvestToolFix;
import com.dreammaster.modfixes.enderIO.FrankenskullFix;

import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;

/**
 * How to add new Stuff: Ask Namikon
 */
public final class GT_CustomLoader {

    private GT_CustomLoader() {}

    public enum AdvancedGTMaterials {

        LuV(OrePrefixes.circuit.get(Materials.LuV), OrePrefixes.wireGt02.get(Materials.YttriumBariumCuprate),
                Materials.VanadiumGallium, OrePrefixes.wireGt02.get(Materials.HSSG),
                OrePrefixes.gemExquisite.get(Materials.Diamond), gregtech.api.enums.ItemList.Gravistar, "blockGlassLuV",
                Materials.get("Rhodium-PlatedPalladium"), Materials.Enderium),

        ZPM(OrePrefixes.circuit.get(Materials.ZPM), OrePrefixes.wireGt04.get(Materials.YttriumBariumCuprate),
                Materials.Naquadah, OrePrefixes.wireGt02.get(Materials.Naquadah),
                OrePrefixes.gemExquisite.get(Materials.GarnetYellow), NHItemList.MysteriousCrystal.get(),
                "blockGlassZPM", Materials.Iridium, Materials.Naquadah),

        UV(OrePrefixes.circuit.get(Materials.UV), OrePrefixes.wireGt08.get(Materials.YttriumBariumCuprate),
                Materials.ElectrumFlux, OrePrefixes.wireGt02.get(Materials.NaquadahAlloy),
                OrePrefixes.gemExquisite.get(Materials.GarnetRed), new ItemStack(Blocks.dragon_egg, 1), "blockGlassUV",
                Materials.Osmium, Materials.Neutronium),

        UHV(OrePrefixes.circuit.get(Materials.UHV), OrePrefixes.wireGt16.get(Materials.YttriumBariumCuprate),
                Materials.Bedrockium, OrePrefixes.wireGt02.get(Materials.Bedrockium), null, null, "blockGlassUHV",
                Materials.Neutronium, Materials.Neutronium),

        UEV(OrePrefixes.circuit.get(Materials.UEV), OrePrefixes.wireGt04.get(Materials.Infinity), Materials.Draconium,
                OrePrefixes.wireGt02.get(Materials.Draconium), null, null, "blockGlassUEV", Materials.Infinity,
                Materials.Infinity),

        UIV(OrePrefixes.circuit.get(Materials.UIV), OrePrefixes.wireGt08.get(Materials.Bedrockium),
                Materials.NetherStar, OrePrefixes.wireGt02.get(Materials.NetherStar), null, null, "blockGlassUIV",
                Materials.TranscendentMetal, Materials.TranscendentMetal),

        UMV(OrePrefixes.circuit.get(Materials.UMV), OrePrefixes.wireGt16.get(Materials.Bedrockium), Materials.Quantium,
                OrePrefixes.wireGt02.get(Materials.Quantium), null, null, "blockGlassUMV", Materials.SpaceTime,
                Materials.SpaceTime);

        private final Object _mCircuit;
        private final Object _mHeatingCoil;
        private final Object _mCoilWire;
        private final Object _mMachineCable;
        private final Object _mMachineCable4;
        private final Object _mGem;
        private final Object _mPowerGem;
        private final Object _mPlate;
        private final Object _mReinfGlass;
        private final Object _mPipe;
        private final Object _mPipeL;

        AdvancedGTMaterials(Object pCircuit, Object pHeatingCoil, Materials pCable, Object pCoilWire, Object pGem,
                Object pPowerGem, Object glass, Materials pPlateMaterial, Materials pPipe) {
            _mCircuit = pCircuit;
            _mHeatingCoil = pHeatingCoil;
            _mCoilWire = pCoilWire;
            _mMachineCable = OrePrefixes.cableGt01.get(pCable);
            _mMachineCable4 = OrePrefixes.cableGt04.get(pCable);
            _mGem = pGem;
            _mPowerGem = pPowerGem;
            _mPlate = OrePrefixes.plate.get(pPlateMaterial);
            _mReinfGlass = glass;
            _mPipe = OrePrefixes.pipeMedium.get(pPipe);
            _mPipeL = OrePrefixes.pipeLarge.get(pPipe);
        }

        public Object getPipe() {
            return _mPipe;
        }

        // A test
        public Object getGlass() {
            return _mReinfGlass;
        }

        public Object getPlate() {
            return _mPlate;
        }

        public Object getPowerGem() {
            return _mPowerGem;
        }

        public Object getGem() {
            return _mGem;
        }

        public Object getCircuit() {
            return _mCircuit;
        }

        public Object getHCoil() {
            return _mHeatingCoil;
        }

        public Object getCable() {
            return _mMachineCable;
        }

        public Object getCable4() {
            return _mMachineCable4;
        }

        public Object getWire() {
            return _mCoilWire;
        }

        public Object getPipeL() {
            return _mPipeL;
        }
    }

    public static void load() {
        if (EnderIO.isModLoaded()) {
            FrankenskullFix.fixEnderIO();
        }
        if (BiomesOPlenty.isModLoaded()) {
            BlockHarvestToolFix.fixBOPHarvestTools();
        }
        GT_Loader_Materials.load();
        GT_Loader_Wires.load();
        GT_Loader_Items.load();
        GT_Loader_Machines.load();
        GT_Recipe_Remover.load();
        GT_Loader_OreDictionary.load();
        GT_MachineRecipeLoader.load();
        GT_CraftingRecipeLoader.load();
        GT_Loader_Molds.load();
        MechanicalArmorRecipes.run();
    }
}
