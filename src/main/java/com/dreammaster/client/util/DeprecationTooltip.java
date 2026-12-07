package com.dreammaster.client.util;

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
