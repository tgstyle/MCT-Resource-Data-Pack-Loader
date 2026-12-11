package mctmods.resourcedatapackloader.core.registration;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class PackEntityMappings {
    private static final String FILE = "rdpl_pack_entities.dat";
    private static final String IDS = "Ids";
    private static final ResourceLocation ENTITIES = new ResourceLocation("minecraft", "entities");

    private PackEntityMappings() {}

    @SubscribeEvent public static void onLoad(WorldEvent.Load event) {
        World world = event.getWorld();
        if (world.isRemote || world.provider.getDimension() != 0) { return; }
        File file = new File(world.getSaveHandler().getWorldDirectory(), FILE);
        Set<String> known = read(file);
        Set<String> ids = new TreeSet<>(known);
        for (EntityVariantDef def : ContentEntities.BY_CLASS.values()) {
            if (def.type != null) { ids.add(def.registryName.toString()); }
        }
        if (ids.size() > known.size()) { write(file, ids); }
    }

    @SuppressWarnings("rawtypes") @SubscribeEvent(priority = EventPriority.LOWEST) public static void onMissing(RegistryEvent.MissingMappings event) {
        if (!ENTITIES.equals(event.getName())) { return; }
        Set<String> seen = null;
        for (Object raw : event.getAllMappings()) {
            RegistryEvent.MissingMappings.Mapping mapping = (RegistryEvent.MissingMappings.Mapping) raw;
            if (mapping.getAction() != RegistryEvent.MissingMappings.Action.DEFAULT) { continue; }
            if (seen == null) { seen = worldList(); }
            if (!seen.contains(mapping.key.toString())) { continue; }
            mapping.ignore();
            ContentLog.LOGGER.warn("Entity type {} is gone from the packs, so the entities of it in this world are skipped and their data is lost", mapping.key);
        }
    }

    private static Set<String> worldList() {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) { return Collections.emptySet(); }
        return read(server.getActiveAnvilConverter().getFile(server.getFolderName(), FILE));
    }

    private static Set<String> read(File file) {
        Set<String> ids = new TreeSet<>();
        if (!file.isFile()) { return ids; }
        try {
            NBTTagCompound root = CompressedStreamTools.read(file);
            if (root == null) { return ids; }
            NBTTagList list = root.getTagList(IDS, Constants.NBT.TAG_STRING);
            for (int index = 0; index < list.tagCount(); index++) { ids.add(list.getStringTagAt(index)); }
        }
        catch (IOException failed) { ContentLog.LOGGER.error("Could not read {}, so its pack entity types are forgotten", file, failed); }
        return ids;
    }

    private static void write(File file, Set<String> ids) {
        NBTTagList list = new NBTTagList();
        for (String id : ids) { list.appendTag(new NBTTagString(id)); }
        NBTTagCompound root = new NBTTagCompound();
        root.setTag(IDS, list);
        try { CompressedStreamTools.write(root, file); }
        catch (IOException failed) { ContentLog.LOGGER.error("Could not write {}, so a removed pack entity type will show Forge's missing entries dialog", file, failed); }
    }
}
