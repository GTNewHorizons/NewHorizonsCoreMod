package com.dreammaster.client.util;

import static gregtech.api.enums.Mods.BuildCraftBuilders;
import static gregtech.api.enums.Mods.BuildCraftCompat;
import static gregtech.api.enums.Mods.BuildCraftFactory;
import static gregtech.api.enums.Mods.BuildCraftRobotics;
import static gregtech.api.enums.Mods.BuildCraftSilicon;
import static gregtech.api.enums.Mods.BuildCraftTransport;
import static gregtech.api.enums.Mods.ElectroMagicTools;
import static gregtech.api.enums.Mods.GraviSuite;
import static gregtech.api.enums.Mods.GraviSuiteNEO;
import static gregtech.api.enums.Mods.IndustrialCraft2;
import static net.minecraftforge.oredict.OreDictionary.WILDCARD_VALUE;

import java.util.Map;

import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;

import com.gtnewhorizon.gtnhlib.util.map.ItemStackMap;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import gregtech.api.enums.Mods;
import gregtech.api.util.GTModHandler;

public final class DeprecationTooltip {

    private static final String REMOVED = "dreamcraft.tooltip.deprecated";
    private static final String USE_MECHANICAL_ARMOR = "dreamcraft.tooltip.deprecated.mechanical_armor";

    private final Map<ItemStack, String> deprecationLangKeys = new ItemStackMap<>();

    public DeprecationTooltip() {
        addItem(IndustrialCraft2, "blockHeatGenerator", REMOVED);
        addItem(IndustrialCraft2, "blockGenerator", 8, REMOVED); // stirling generator
        addItem(IndustrialCraft2, "blockElectric", REMOVED); // BatBox, MFE, MFSU, CESU, and the LV to EV transformers
        addItem(IndustrialCraft2, "blockChargepad", REMOVED);
        addItem(IndustrialCraft2, "blockMachine2", 15, REMOVED); // condenser
        addItem(IndustrialCraft2, "blockMachine3", 0, REMOVED); // steam generator
        addItem(IndustrialCraft2, "blockPersonal", 0, REMOVED); // personal safe
        addItem(IndustrialCraft2, "blockFoam", REMOVED);
        addItem(IndustrialCraft2, "blockReinforcedFoam", REMOVED);
        addItem(IndustrialCraft2, "blockWall", REMOVED);
        addItem(IndustrialCraft2, "itemPartCFPowder", REMOVED);
        addItem(IndustrialCraft2, "itemFoamSprayer", REMOVED);
        addItem(IndustrialCraft2, "itemArmorCFPack", REMOVED);
        addItem(IndustrialCraft2, "itemContainmentbox", REMOVED);
        addItem(IndustrialCraft2, "itemToolHoe", REMOVED);
        addItem(IndustrialCraft2, "itemTreetapElectric", REMOVED);
        addItem(IndustrialCraft2, "itemArmorNanoHelmet", USE_MECHANICAL_ARMOR);
        addItem(IndustrialCraft2, "itemArmorNanoChestplate", USE_MECHANICAL_ARMOR);
        addItem(IndustrialCraft2, "itemArmorNanoLegs", USE_MECHANICAL_ARMOR);
        addItem(IndustrialCraft2, "itemArmorNanoBoots", USE_MECHANICAL_ARMOR);
        addItem(IndustrialCraft2, "itemArmorQuantumHelmet", USE_MECHANICAL_ARMOR);
        addItem(IndustrialCraft2, "itemArmorQuantumChestplate", USE_MECHANICAL_ARMOR);
        addItem(IndustrialCraft2, "itemArmorQuantumLegs", USE_MECHANICAL_ARMOR);
        addItem(IndustrialCraft2, "itemArmorQuantumBoots", USE_MECHANICAL_ARMOR);
        addItem(GraviSuite, "advLappack", REMOVED);
        addItem(GraviSuite, "ultimateLappack", REMOVED);
        addItem(GraviSuite, "advJetpack", REMOVED);
        addItem(GraviSuite, "advDDrill", REMOVED);
        addItem(GraviSuite, "advChainsaw", REMOVED);
        addItem(GraviSuite, "graviChestPlate", USE_MECHANICAL_ARMOR);
        addItem(GraviSuite, "advNanoChestPlate", USE_MECHANICAL_ARMOR);
        addItem(GraviSuiteNEO, "epicLappack", REMOVED);
        addItem(ElectroMagicTools, "NanosuitWing", USE_MECHANICAL_ARMOR);
        addItem(ElectroMagicTools, "QuantumWing", USE_MECHANICAL_ARMOR);
        addItem(ElectroMagicTools, "itemArmorQuantumChestplate", USE_MECHANICAL_ARMOR);
        addItem(ElectroMagicTools, "NanosuitGogglesRevealing", USE_MECHANICAL_ARMOR);
        addItem(ElectroMagicTools, "QuantumGogglesRevealing", USE_MECHANICAL_ARMOR);
        addItem(ElectroMagicTools, "NanoBootsTraveller", USE_MECHANICAL_ARMOR);
        addItem(ElectroMagicTools, "QuantumBootsTraveller", USE_MECHANICAL_ARMOR);
        addItem(BuildCraftBuilders, "fillerBlock", REMOVED);
        addItem(BuildCraftBuilders, "builderBlock", REMOVED);
        addItem(BuildCraftBuilders, "architectBlock", REMOVED);
        addItem(BuildCraftBuilders, "libraryBlock", REMOVED);
        addItem(BuildCraftFactory, "autoWorkbenchBlock", REMOVED);
        addItem(BuildCraftFactory, "floodGateBlock", REMOVED);
        addItem(BuildCraftRobotics, "zonePlan", REMOVED);
        addItem(BuildCraftRobotics, "requester", REMOVED);
        addItem(BuildCraftRobotics, "robot", REMOVED);
        addItem(BuildCraftRobotics, "robotStation", REMOVED);
        addItem(BuildCraftSilicon, "laserTableBlock", REMOVED); // Assembly, Integration, and the other tables
        addItem(BuildCraftTransport, "pipeFacade", REMOVED);
        addItem(BuildCraftTransport, "pipeGate", REMOVED);
        addItem(BuildCraftTransport, "pipeWire", REMOVED);
        addItem(BuildCraftTransport, "pipePlug", REMOVED);
        addItem(BuildCraftTransport, "pipeLens", REMOVED);
        addItem(BuildCraftTransport, "pipePowerAdapter", REMOVED);
        addItem(BuildCraftTransport, "pipeWaterproof", REMOVED);
        addItem(BuildCraftTransport, "gateCopier", REMOVED);
        addItem(BuildCraftTransport, "filteredBufferBlock", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemswood", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsemerald", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemscobblestone", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsstone", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsquartz", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsiron", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsgold", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsdiamond", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsobsidian", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemslapis", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsdaizuli", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemssandstone", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsvoid", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsemzuli", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsstripes", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipeitemsclay", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidswood", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidscobblestone", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidsstone", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidsquartz", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidsiron", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidsgold", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidsemerald", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidsdiamond", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidssandstone", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidsvoid", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidsclay", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipefluidsobsidian", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipepowerwood", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipepowercobblestone", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipepowerstone", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipepowerquartz", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipepoweriron", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipepowergold", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipepowerdiamond", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipepoweremerald", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipepowersandstone", REMOVED);
        addItem(BuildCraftTransport, "item.buildcraftPipe.pipestructurecobblestone", REMOVED);
        addItem(BuildCraftCompat, "item.buildcraftPipe.pipeitemspropolis", REMOVED);
    }

    @SubscribeEvent
    public void onItemTooltip(ItemTooltipEvent event) {
        if (event.toolTip.isEmpty()) return;
        String langKey = deprecationLangKeys.get(event.itemStack);
        if (langKey == null) return;
        event.toolTip.add(1, StatCollector.translateToLocal(langKey)); // under the item name
    }

    private void addItem(Mods mod, String registryName, String langKey) {
        addItem(mod, registryName, WILDCARD_VALUE, langKey);
    }

    private void addItem(Mods mod, String registryName, int meta, String langKey) {
        if (!mod.isModLoaded()) return;
        deprecationLangKeys.put(GTModHandler.getModItem(mod.ID, registryName, 1, meta), langKey);
    }
}
