package com.dreammaster.scripts;

import static gregtech.api.enums.Mods.ExtraUtilities;
import static gregtech.api.enums.Mods.Thaumcraft;
import static gregtech.api.enums.Mods.TinkerConstruct;
import static gregtech.api.enums.Mods.UtilitiesInExcess;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.minecraft.util.EnumChatFormatting;

import com.dreammaster.main.MainRegistry;

public class ScriptLoader {

    public static void run() {
        IScriptLoader.missing.setStackDisplayName(EnumChatFormatting.RED + "Missing item! Please report it on github!");

        List<IScriptLoader> scripts = new ArrayList<>(
                Arrays.asList(
                        new ScriptAdvancedBackpacks(),
                        new ScriptAdvancedSolarPanel(),
                        new ScriptAE2FC(),
                        new ScriptAE2WC(),
                        new ScriptAFSU(),
                        new ScriptAkashicTome(),
                        new ScriptAmunRa(),
                        new ScriptAppliedEnergistics2(),
                        new ScriptArchitectureCraft(),
                        new ScriptAutomagy(),
                        new ScriptAvaritiaAddons(),
                        new ScriptBackpack(),
                        new ScriptBattleGear(),
                        new ScriptBetterBuildersWands(),
                        new ScriptBetterQuesting(),
                        new ScriptBiblioCraft(),
                        new ScriptBiblioWoodsBoP(),
                        new ScriptBiblioWoodsForestry(),
                        new ScriptBiblioWoodsNatura(),
                        new ScriptBinniesCore(),
                        new ScriptBinniesMods(),
                        new ScriptBiomesOPlenty(),
                        new ScriptBloodArsenal(),
                        new ScriptBloodMagic(),
                        new ScriptBotany(),
                        new ScriptBuildCraft(),
                        new ScriptCarpentersBlocks(),
                        new ScriptCatWalk(),
                        new ScriptChisel(),
                        new ScriptCompactKineticGenerators(),
                        new ScriptComputronics(),
                        new ScriptCoreMod(),
                        new ScriptMoldRecycling(),
                        new ScriptCreosoteBucketFuelValue(),
                        new ScriptDraconicEvolution(),
                        new ScriptEFR(),
                        new ScriptEMT(),
                        new ScriptEnderIO(),
                        new ScriptEnderZoo(),
                        new ScriptEnhancedLootBags(),
                        new ScriptExtraBees(),
                        new ScriptExtraTrees(),
                        new ScriptUtilitiesInExcess(),
                        new ScriptFloodLight(),
                        new ScriptForbiddenMagic(),
                        new ScriptForestry(),
                        new ScriptForgeMultipart(),
                        new ScriptFoundryRecipes(),
                        new ScriptGadomancy(),
                        new ScriptGalacticraft(),
                        new ScriptGalaxySpace(),
                        new ScriptGendustry(),
                        new ScriptGenetics(),
                        new ScriptGraviSuite(),
                        new ScriptGregtech(),
                        new ScriptGregtechPlusPlus(),
                        new ScriptHardcoreEnderExpansion(),
                        new ScriptHarvestcraft(),
                        new ScriptFether(),
                        new ScriptHoloInventory(),
                        new ScriptIguanaTweaks(),
                        new ScriptIndustrialApiary(),
                        new ScriptIndustrialCraft(),
                        new ScriptIronChests(),
                        new ScriptIronChestsMinecarts(),
                        new ScriptIronTankMinecarts(),
                        new ScriptJABBA(),
                        new ScriptLogisticPipes(),
                        new ScriptMagicBees(),
                        new ScriptMalisDoors(),
                        new ScriptMatterManipulator(),
                        new ScriptMechworks(),
                        new ScriptMinecraft(),
                        new ScriptNanochipRecipes(),
                        new ScriptNatura(),
                        new ScriptNuclearControl(),
                        new ScriptOpenBlocks(),
                        new ScriptOpenComputers(),
                        new ScriptOpenModularTurrets(),
                        new ScriptProjectRed(),
                        new ScriptRailcraft(),
                        new ScriptRandomBoubles(),
                        new ScriptRandomThings(),
                        new ScriptRemoteIO(),
                        new ScriptRunicTablet(),
                        new ScriptSGCraft(),
                        new ScriptSleepingBags(),
                        new ScriptSpiceOfLife(),
                        new ScriptStevesCarts(),
                        new ScriptStevesFactoryManager(),
                        new ScriptSuperSolarPanels(),
                        new ScriptTaintedMagic(),
                        new ScriptThaumcraft(),
                        new ScriptThaumicEnergistics(),
                        new ScriptThaumicBases(),
                        new ScriptThaumicExploration(),
                        new ScriptThaumicHorizons(),
                        new ScriptThaumicMachina(),
                        new ScriptTinkersConstruct(),
                        new ScriptTinkersDefence(),
                        new ScriptTranslocator(),
                        new ScriptTwilightForest(),
                        new ScriptVendingMachine(),
                        new ScriptWarpTheory(),
                        new ScriptWirelessRedstone(),
                        new ScriptWitchery(),
                        new ScriptTB(),
                        ScriptZZClientOnly.instance));

        // If you access any classes from the mod, you have to put it behind one of these handlers
        // because it will otherwise always be classloaded and crash. This is gross.
        if (TinkerConstruct.isModLoaded() && UtilitiesInExcess.isModLoaded()) {
            scripts.add(new ScriptAvaritia());
        }
        if (Thaumcraft.isModLoaded()) {
            scripts.add(new ScriptTCCoreMod());
            scripts.add(new ScriptThaumicTinkerer());
        }

        ArrayList<String> errored = new ArrayList<>();
        final long totalTimeStart = System.nanoTime();
        for (IScriptLoader script : scripts) {
            if (script.isScriptLoadable()) {
                try {
                    final long timeStart = System.nanoTime();
                    script.loadRecipes();
                    final long timeToLoad = System.nanoTime() - timeStart;
                    MainRegistry.LOGGER.info(
                            "Loaded {} script in {} ns ({} ms).",
                            script.getScriptName(),
                            timeToLoad,
                            timeToLoad / 1_000_000);
                } catch (Exception ex) {
                    errored.add(script.getScriptName());
                    MainRegistry.LOGGER
                            .error("There was an error while loading {}! Printing stacktrace:", script.getScriptName());
                    ex.printStackTrace();
                }
            } else {
                MainRegistry.LOGGER
                        .info("Missing dependencies to load {} script. It won't be loaded.", script.getScriptName());
            }
        }
        final long totalTimeToLoad = System.nanoTime() - totalTimeStart;
        MainRegistry.LOGGER.info("Script loader took {} ns ({} ms).", totalTimeToLoad, totalTimeToLoad / 1_000_000);
        if (!errored.isEmpty()) throw new RuntimeException(
                "Scripts " + errored + " thrown an exception! Scroll up the log to see the stacktrace!");
    }
}
