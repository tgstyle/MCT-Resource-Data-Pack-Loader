package mctmods.resourcedatapackloader.common.pack.definitions.portals;

public final class PortalDef {
    public static final String OWNER = "owner";
    public static final String TEAM = "team";
    public static final String EVERYONE = "everyone";
    public final int dimension;
    public final int returnDimension;
    public final String gate;
    public final int cooldown;
    public final boolean platform;
    public final String platformBlock;
    public final String sound;
    public final boolean owned;
    public final boolean walkIn;
    public final boolean sameLanding;
    public final boolean sameHeightWindow;
    public final boolean avoidStructures;
    public final boolean torches;
    public final int useRange;
    public final boolean mounted;
    public final boolean returnToOrigin;
    public final String allow;
    public final PortalEntities entities;

    public PortalDef(int dimension, int returnDimension, String gate, int cooldown, boolean platform, String platformBlock, String sound, boolean owned, boolean walkIn, boolean sameLanding, boolean sameHeightWindow, boolean avoidStructures, boolean torches, int useRange, boolean mounted, boolean returnToOrigin, String allow, PortalEntities entities) {
        this.dimension = dimension;
        this.returnDimension = returnDimension;
        this.gate = gate;
        this.cooldown = cooldown;
        this.platform = platform;
        this.platformBlock = platformBlock;
        this.sound = sound;
        this.owned = owned;
        this.walkIn = walkIn;
        this.sameLanding = sameLanding;
        this.sameHeightWindow = sameHeightWindow;
        this.avoidStructures = avoidStructures;
        this.torches = torches;
        this.useRange = useRange;
        this.mounted = mounted;
        this.returnToOrigin = returnToOrigin;
        this.allow = allow;
        this.entities = entities;
    }

    public boolean everyone() { return EVERYONE.equals(allow); }

    public boolean teamWide() { return TEAM.equals(allow); }
}
