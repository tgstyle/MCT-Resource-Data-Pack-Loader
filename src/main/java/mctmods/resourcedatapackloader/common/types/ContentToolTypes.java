package mctmods.resourcedatapackloader.common.types;

import java.util.List;

public final class ContentToolTypes {
    public static final String HOE = "hoe";
    public static final String SWORD = "sword";
    public static final List<String> HARVEST = List.of("pickaxe", "axe", "shovel", HOE, SWORD);

    private ContentToolTypes() {}
}
