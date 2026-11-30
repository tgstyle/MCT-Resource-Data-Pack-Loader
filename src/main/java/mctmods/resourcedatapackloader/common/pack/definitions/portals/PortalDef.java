package mctmods.resourcedatapackloader.common.pack.definitions.portals;

import net.minecraft.resources.ResourceLocation;

public record PortalDef(ResourceLocation dimension, ResourceLocation returnDimension, String gate, int cooldown, boolean platform, String platformBlock, String sound, boolean owned, boolean walkIn,
        boolean sameLanding, boolean sameHeightWindow, boolean avoidStructures, boolean torches, int useRange, boolean mounted, boolean returnToOrigin, String allow, PortalEntities entities) {
    public static final String OWNER = "owner";
    public static final String TEAM = "team";
    public static final String EVERYONE = "everyone";

    public boolean everyone() { return EVERYONE.equals(allow); }

    public boolean teamWide() { return TEAM.equals(allow); }
}
