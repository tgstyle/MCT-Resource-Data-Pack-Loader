package mctmods.resourcedatapackloader.core.integration.evilcraft;

import mctmods.resourcedatapackloader.core.util.bridge.CyclopsRegistryTarget;

abstract class EvilCraftRegistryTarget extends CyclopsRegistryTarget {
    EvilCraftRegistryTarget(String block) { super(block, "EvilCraft"); }
}
