package mctmods.resourcedatapackloader.common.portals;

import mctmods.resourcedatapackloader.common.blocks.fluid.FluidTouch;
import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortalBlock;
import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.gates.PortalStorage;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.DimensionPortalDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortalFrameDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;

public final class ContentPortals {
    private static final String PREFIX = "portal_";
    private static volatile List<Binding> bound = List.of();
    private static volatile Set<Fluid> litFluids = Set.of();
    private static volatile Set<Block> frameBlocks = Set.of();

    private ContentPortals() {}

    public static ResourceLocation blockName(ResourceLocation dimension) { return ResourceLocation.fromNamespaceAndPath(dimension.getNamespace(), PREFIX + dimension.getPath()); }

    public static Map<ResourceLocation, DimensionDef> opening() {
        Map<ResourceLocation, DimensionDef> out = new LinkedHashMap<>();
        if (Config.contentOff()) { return out; }
        for (DimensionDef def : ContentDimensions.available()) {
            if (def.portal() != null) { out.put(def.key(), def); }
        }
        return out;
    }

    public static void prepare() {
        int made = 0;
        for (Map.Entry<ResourceLocation, DimensionDef> entry : opening().entrySet()) {
            DimensionDef dimension = entry.getValue();
            DimensionPortalDef portal = dimension.portal();
            if (portal == null) { continue; }
            ResourceLocation name = blockName(entry.getKey());
            if (ContentRegistry.hasDef(name)) { continue; }
            BlockDef def = ContentParser.block(name, blockJson(entry.getKey(), portal));
            if (def == null) { continue; }
            ContentRegistry.addDef(def);
            made++;
        }
        if (made > 0) { ContentLog.LOGGER.info("{} dimension(s) bring a portal block of their own", made); }
    }

    private static String blockJson(ResourceLocation dimension, DimensionPortalDef portal) {
        JsonObject json = new JsonObject();
        json.addProperty("type", "portal");
        json.addProperty("material", "portal");
        json.addProperty("renderLayer", "translucent");
        json.addProperty("opaque", false);
        json.addProperty("fullCube", false);
        json.addProperty("tint", "#" + String.format("%06X", portal.color() & 0xFFFFFF));
        JsonObject variant = new JsonObject();
        variant.addProperty("hardness", -1);
        variant.addProperty("light", 11);
        JsonObject variants = new JsonObject();
        variants.add(PREFIX + dimension.getPath(), variant);
        json.add("variants", variants);
        json.add("portal", travel(dimension, portal));
        return json.toString();
    }

    private static JsonObject travel(ResourceLocation dimension, DimensionPortalDef portal) {
        JsonObject travel = new JsonObject();
        travel.addProperty("dimension", dimension.toString());
        travel.addProperty("returnDimension", portal.travel().returnDimension().toString());
        travel.addProperty("gate", portal.travel().gate());
        travel.addProperty("cooldown", portal.travel().cooldown());
        travel.addProperty("platform", portal.travel().platform());
        travel.addProperty("platformBlock", portal.travel().platformBlock());
        travel.addProperty("sound", portal.travel().sound());
        travel.addProperty("owned", portal.travel().owned());
        travel.addProperty("landing", portal.travel().sameLanding() ? "same" : "surface");
        travel.addProperty("sameHeight", portal.travel().sameHeightWindow() ? "window" : "absolute");
        travel.addProperty("avoidStructures", portal.travel().avoidStructures());
        travel.addProperty("torches", portal.travel().torches());
        travel.addProperty("useRange", portal.travel().useRange());
        travel.addProperty("mounted", portal.travel().mounted());
        travel.addProperty("returnTo", portal.travel().returnToOrigin() ? "origin" : "fixed");
        travel.addProperty("allow", portal.travel().allow());
        travel.add("entities", portal.travel().entities().toJson());
        travel.addProperty("walkIn", true);
        return travel;
    }

    public static void bind() {
        ContentPortalFrames.resolve();
        List<Binding> made = new ArrayList<>();
        Set<String> claimed = new LinkedHashSet<>();
        for (Map.Entry<ResourceLocation, DimensionDef> entry : opening().entrySet()) {
            DimensionDef dimension = entry.getValue();
            DimensionPortalDef portal = dimension.portal();
            if (portal == null) { continue; }
            Item igniter = portal.ignitedBy().isEmpty() ? null : ContentStacks.item(ResourceLocation.tryParse(portal.ignitedBy()));
            if (igniter == null && !portal.ignitedBy().isEmpty()) { ContentLog.LOGGER.error("Dimension {} is lit by {}, which no mod registers, so nothing can open it", entry.getKey(), portal.ignitedBy()); }
            Fluid fluid = portal.ignitedByFluid().isEmpty() ? null : FluidTouch.named(portal.ignitedByFluid());
            if (fluid == null && !portal.ignitedByFluid().isEmpty()) { ContentLog.LOGGER.error("Dimension {} is lit by fluid {}, which is not a loaded fluid with a block, so lighting it that way is off", entry.getKey(), portal.ignitedByFluid()); }
            if (fluid != null && !portal.lightGate().isEmpty()) {
                ContentLog.LOGGER.error("Dimension {} sets lightGate and is lit by fluid {}, which has no player to check the gate for, so lighting it by fluid is off", entry.getKey(), portal.ignitedByFluid());
                fluid = null;
            }
            if (igniter == null && fluid == null) { continue; }
            ContentRegistry.BlockEntry held = ContentRegistry.block(blockName(entry.getKey()));
            if (held == null || !(held.block() instanceof ContentPortalBlock block)) {
                ContentLog.LOGGER.error("Dimension {} has no portal block of its own, so it was never registered and cannot be opened", entry.getKey());
                continue;
            }
            List<PortalFrameDef> frames = new ArrayList<>();
            List<PortalFrameDef> itemFrames = new ArrayList<>();
            List<PortalFrameDef> fluidFrames = new ArrayList<>();
            for (String name : portal.frames()) {
                PortalFrameDef frame = ContentPortalFrames.byName(name);
                if (frame == null) {
                    ContentLog.LOGGER.error("Dimension {} asks for portal frame {}, which no pack provides", entry.getKey(), name);
                    continue;
                }
                boolean byItem = igniter != null && claimed.add(frame.key() + " lit by " + portal.ignitedBy());
                if (igniter != null && !byItem) {
                    ContentLog.LOGGER.error("Portal frame {} lit by {} is already claimed by another dimension, so {} leaves it alone", frame.key(), portal.ignitedBy(), entry.getKey());
                }
                boolean byFluid = fluid != null && claimed.add(frame.key() + " lit by fluid " + portal.ignitedByFluid());
                if (fluid != null && !byFluid) {
                    ContentLog.LOGGER.error("Portal frame {} lit by fluid {} is already claimed by another dimension, so {} leaves it alone", frame.key(), portal.ignitedByFluid(), entry.getKey());
                }
                if (byItem) { itemFrames.add(frame); }
                if (byFluid) { fluidFrames.add(frame); }
                if (byItem || byFluid) { frames.add(frame); }
            }
            if (frames.isEmpty()) { continue; }
            made.add(new Binding(entry.getKey(), dimension, portal, igniter, fluid, frames, itemFrames, fluidFrames, block));
        }
        Set<Fluid> lit = new HashSet<>();
        List<PortalFrameDef> wet = new ArrayList<>();
        for (Binding binding : made) {
            if (binding.fluid() == null) { continue; }
            lit.add(binding.fluid());
            wet.addAll(binding.fluidFrames());
        }
        litFluids = Set.copyOf(lit);
        frameBlocks = ContentPortalFrames.frameBlocks(wet);
        if (!made.isEmpty()) { ContentLog.LOGGER.info("{} dimension(s) can be opened by building a frame and lighting it", made.size()); }
        bound = List.copyOf(made);
    }

    public static List<Binding> bindings() { return bound; }

    @Nullable public static Binding forBlock(Block block) {
        for (Binding binding : bindings()) {
            if (binding.block() == block) { return binding; }
        }
        return null;
    }

    @Nullable public static Lighting find(Level level, BlockPos clicked, @Nullable Direction face, ItemStack held) {
        if (held.isEmpty()) { return null; }
        for (Binding binding : bindings()) {
            if (binding.igniter() == null || held.getItem() != binding.igniter()) { continue; }
            if (binding.blockedIn(level)) { continue; }
            for (PortalFrameDef frame : binding.itemFrames()) {
                for (BlockPos candidate : candidates(level, clicked, face)) {
                    PortalFit fit = ContentPortalFrames.fit(level, candidate, frame);
                    if (fit != null) { return new Lighting(binding, fit, candidate); }
                }
            }
            if (!level.isClientSide()) { ContentLog.LOGGER.debug("{} was held against {} and nothing there answers a frame of {}", held.getItem(), clicked, binding.name()); }
        }
        return null;
    }

    public static boolean fluidLit() { return !litFluids.isEmpty(); }

    public static void lightByFluid(ServerLevel level, BlockPos at, BlockState state) {
        Fluid fluid = FluidTouch.sourceOf(state.getFluidState());
        if (fluid == null || !litFluids.contains(fluid) || !besideFrame(level, at)) { return; }
        for (Binding binding : bindings()) {
            if (binding.fluid() != fluid || binding.blockedIn(level)) { continue; }
            for (PortalFrameDef frame : binding.fluidFrames()) {
                PortalFit fit = ContentPortalFrames.fit(level, at, frame, null, fluid);
                if (fit == null) { continue; }
                lit(level, fit, binding, null);
                fill(level, fit, binding, null);
                ContentLog.LOGGER.debug("{} was lit by {} at {} and opened {}: {} block(s) of portal in it", fit.frame().name(), binding.portal().ignitedByFluid(), at, binding.name(), fit.size());
                return;
            }
        }
    }

    private static boolean besideFrame(Level level, BlockPos at) {
        for (Direction side : Direction.values()) {
            BlockPos beside = at.relative(side);
            if (level.isLoaded(beside) && frameBlocks.contains(level.getBlockState(beside).getBlock())) { return true; }
        }
        return false;
    }

    private static void lit(Level level, PortalFit fit, Binding binding, @Nullable ServerPlayer player) {
        String portal = blockName(binding.name()).toString();
        ScriptEventHandlers.portalLit(level, fit.holes().getFirst(), player, portal);
        if (player != null) { CardEvents.portal(player, CardRule.PORTAL_LIT, portal); }
    }

    public enum Light { NONE, REFUSED, LIT }

    public static Light light(Level level, BlockPos clicked, @Nullable Direction face, ItemStack held, ServerPlayer player) {
        if (level.isClientSide()) { return Light.NONE; }
        Lighting found = find(level, clicked, face, held);
        if (found == null) { return Light.NONE; }
        GateDef gate = found.binding().portal().lightGate().isEmpty() ? null : ContentGates.find(found.binding().portal().lightGate());
        if (gate != null && ContentGates.bars(player, gate)) {
            ContentGates.refuse(player, gate);
            return Light.REFUSED;
        }
        lit(level, found.fit(), found.binding(), player);
        fill(level, found.fit(), found.binding(), player);
        PortalFit fit = found.fit();
        ContentLog.LOGGER.debug("{} was lit at {} and opened {}: {} by {} {}, {} block(s) of portal in it", fit.frame().name(), found.at(), found.binding().name(), fit.columns(), fit.rows(), fit.flat() ? "lying flat" : fit.alongX() ? "standing along x" : "standing along z", fit.size());
        return Light.LIT;
    }

    private static List<BlockPos> candidates(Level level, BlockPos clicked, @Nullable Direction face) {
        List<BlockPos> out = new ArrayList<>();
        if (face != null && level.isEmptyBlock(clicked.relative(face))) { out.add(clicked.relative(face)); }
        for (Direction side : Direction.values()) {
            BlockPos beside = clicked.relative(side);
            if (!out.contains(beside) && level.isEmptyBlock(beside)) { out.add(beside); }
        }
        return out;
    }

    public static void fill(Level level, PortalFit fit, Binding binding, @Nullable ServerPlayer lighter) {
        BlockState state = binding.block().oriented(fit);
        for (BlockPos hole : fit.holes()) {
            level.setBlock(hole, state, Block.UPDATE_CLIENTS);
            if (lighter != null) { PortalStorage.add(lighter.serverLevel(), hole, lighter.getUUID()); }
        }
    }

    @Nullable public static PortalFit fitAt(Level level, BlockPos pos, Binding binding) { return fitAt(level, pos, binding, null); }

    @Nullable private static PortalFit fitAt(Level level, BlockPos pos, Binding binding, @Nullable BlockPos broken) {
        for (PortalFrameDef frame : binding.frames()) {
            PortalFit found = ContentPortalFrames.fit(level, pos, frame, broken);
            if (found != null) { return found; }
        }
        return null;
    }

    public static void shaken(Level level, BlockPos pos, BlockState broken) {
        if (level.isClientSide() || !frameBlock(broken)) { return; }
        int reach = 0;
        for (Binding binding : bindings()) {
            for (PortalFrameDef frame : binding.frames()) { reach = Math.max(reach, Math.max(frame.rows().size(), Math.max(frame.maxWidth(), frame.maxHeight()))); }
        }
        if (reach == 0) { return; }
        List<BlockPos> going = new ArrayList<>();
        for (BlockPos at : BlockPos.betweenClosed(pos.offset(-reach, -reach, -reach), pos.offset(reach, reach, reach))) {
            if (!level.isLoaded(at)) { continue; }
            Binding binding = forBlock(level.getBlockState(at).getBlock());
            if (binding == null || fitAt(level, at, binding, pos) != null) { continue; }
            going.add(at.immutable());
        }
        for (BlockPos at : going) { level.removeBlock(at, false); }
        if (!going.isEmpty()) { ContentLog.LOGGER.debug("A frame block broken at {} left {} portal block(s) with nothing holding them, so they went out", pos, going.size()); }
    }

    private static boolean frameBlock(BlockState broken) {
        for (Binding binding : bindings()) {
            for (PortalFrameDef frame : binding.frames()) {
                for (BlockMatchDef wanted : frame.legend().values()) {
                    if (ContentPortalFrames.matches(broken, wanted)) { return true; }
                }
            }
        }
        return false;
    }

    public static boolean standing(Level level, BlockPos pos, Binding binding) { return fitAt(level, pos, binding) != null; }

    public record Lighting(Binding binding, PortalFit fit, BlockPos at) {}

    public record Binding(ResourceLocation name, DimensionDef dimension, DimensionPortalDef portal, @Nullable Item igniter, @Nullable Fluid fluid, List<PortalFrameDef> frames, List<PortalFrameDef> itemFrames, List<PortalFrameDef> fluidFrames, ContentPortalBlock block) {
        private boolean blockedIn(Level level) { return level.dimension().location().equals(name) && portal.noLightBack(); }
    }
}
