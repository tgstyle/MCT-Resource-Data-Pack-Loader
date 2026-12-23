package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.client.events.ClientWhen;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.client.util.ClientDiet;
import mctmods.resourcedatapackloader.client.util.ClientWeights;
import mctmods.resourcedatapackloader.common.affixes.ContentAffixes;
import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.containers.ContainerLinks;
import mctmods.resourcedatapackloader.common.diet.ContentDiet;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;
import mctmods.resourcedatapackloader.common.itemlocks.ContentItemLocks;
import mctmods.resourcedatapackloader.common.items.ContentContainerBlockItem;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.GrowSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.WaterDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.EnderOwner;
import mctmods.resourcedatapackloader.common.recipes.RecipeLocks;
import mctmods.resourcedatapackloader.common.rules.ContentGrowWater;
import mctmods.resourcedatapackloader.common.pack.definitions.weights.WeightDef;
import mctmods.resourcedatapackloader.common.soulbound.ContentSoulbound;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.tooltips.ContentTooltips;
import mctmods.resourcedatapackloader.common.weights.CarriedWeight;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.core.config.Config;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.item.FireworkStarItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

public final class PackTooltips {
    private PackTooltips() {}

    private static Component text(String line) { return (I18n.exists(line) ? Component.translatable(line) : Component.literal(line)).withStyle(ChatFormatting.GRAY); }

    private static void describe(ItemEnchantments enchantments, ItemStack stack, List<Component> tooltip) {
        for (Object2IntMap.Entry<Holder<Enchantment>> entry : enchantments.entrySet()) {
            List<ContentTooltips.Rule> rules = entry.getKey().unwrapKey().map(key -> ContentTooltips.forEnchantment(key.location())).orElse(List.of());
            int name = rules.isEmpty() ? -1 : tooltip.indexOf(Enchantment.getFullname(entry.getKey(), entry.getIntValue()));
            if (name < 0) { continue; }
            int cursor = name + 1;
            for (ContentTooltips.Rule rule : rules) {
                if (!shown(rule)) { continue; }
                int before = tooltip.size();
                int next = place(tooltip, rule, stack, name + 1, cursor);
                if (rule.position == ContentTooltips.NO_POSITION) { cursor = next; }
                else if (next - rule.lines.size() == cursor) { cursor = next; }
                else if (next - rule.lines.size() < cursor) { cursor += tooltip.size() - before; }
            }
        }
    }

    private static boolean shown(ContentTooltips.Rule rule) { return (!rule.shift || Screen.hasShiftDown()) && with(rule, Minecraft.getInstance().player); }

    private static boolean with(ContentTooltips.Rule rule, @Nullable LocalPlayer player) {
        if (rule.when == null) { return true; }
        if (player == null || !ClientWhen.met(rule.when, player)) { return false; }
        return rule.when.script == null || ClientScripts.allows(rule.when.script, rule.source, player);
    }

    private static Component line(ContentTooltips.Line line, ItemStack stack) {
        String translated = translated(line.raw());
        if (translated.indexOf('{') < 0) { return text(line.raw()); }
        ClientLevel level = Minecraft.getInstance().level;
        return Component.literal(line.render(stack, translated, level == null ? null : level.registryAccess())).withStyle(ChatFormatting.GRAY);
    }

    private static int place(List<Component> tooltip, ContentTooltips.Rule rule, ItemStack stack, int from, int fallback) {
        int at = rule.position == ContentTooltips.NO_POSITION ? fallback : from + rule.position;
        boolean replace = rule.replace;
        if (at >= tooltip.size()) {
            at = tooltip.size();
            replace = false;
        }
        for (ContentTooltips.Line line : rule.lines) {
            if (replace) {
                tooltip.set(at, line(line, stack));
                replace = false;
            } else {
                tooltip.add(at, line(line, stack));
            }
            at++;
        }
        return at;
    }

    private static String translated(String line) { return I18n.exists(line) ? I18n.get(line) : line; }

    private static void weight(ItemStack stack, List<Component> tooltip) {
        WeightDef settings = ContentWeights.settings();
        if (Config.content.vanillaClients() || !settings.tooltip || !ContentWeights.any() || stack.isEmpty()) { return; }
        Player player = Minecraft.getInstance().player;
        if (player == null) { return; }
        long single = ContentWeights.of(stack);
        long held = CarriedWeight.single(player, stack, settings) - single;
        if (single > 0L) {
            String each = ClientWeights.format(single);
            tooltip.add(Component.literal(stack.getCount() > 1 ? I18n.get("rdpl.weight.stack", each, ClientWeights.format((single + held) * stack.getCount())) : I18n.get("rdpl.weight.line", each)).withStyle(ChatFormatting.GRAY));
        }
        if (held > 0L) { tooltip.add(Component.literal(I18n.get("rdpl.weight.contents", ClientWeights.format(held))).withStyle(ChatFormatting.GRAY)); }
    }

    private static void kept(ItemStack stack, List<Component> tooltip) {
        if (!(ContentContainerBlockItem.holdsKept(stack) || ContentContainerItem.listsContents(stack))) { return; }
        long held = stack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).nonEmptyStream().count();
        if (held > 0L) { tooltip.add(Component.translatable("rdpl.container.kept", held).withStyle(ChatFormatting.GRAY)); }
    }

    private static void container(ItemStack stack, List<Component> tooltip) {
        Item item = stack.getItem();
        ContainerDef def = item instanceof ContentContainerItem pouch ? pouch.holds() : Block.byItem(item) instanceof ContentContainerBlock block ? block.container() : null;
        if (Config.content.vanillaClients() || def == null || !def.tooltip()) { return; }
        if (def.ender()) { tooltip.add(Component.translatable(def.enderOwner() == EnderOwner.TEAM ? "rdpl.container.tooltip.ender.team" : def.enderOwner() == EnderOwner.PLACER ? "rdpl.container.tooltip.ender.placer" : "rdpl.container.tooltip.ender").withStyle(ChatFormatting.GRAY)); }
        Block places = ContainerLinks.placedAs(item);
        if (places != null) { tooltip.add(Component.translatable("rdpl.container.tooltip.places", places.getName()).withStyle(ChatFormatting.GRAY)); }
        ItemStack washed = ContainerLinks.washed(stack);
        if (!washed.isEmpty()) { tooltip.add(Component.translatable("rdpl.container.tooltip.washes", washed.getHoverName()).withStyle(ChatFormatting.GRAY)); }
        if (def.uses() > 0) { tooltip.add(Component.translatable("rdpl.container.tooltip.uses", Math.max(0, def.uses() - ContentContainerItem.used(stack))).withStyle(ChatFormatting.GRAY)); }
        if (!def.curioSlot().isEmpty()) { tooltip.add(Component.translatable("rdpl.container.tooltip.bauble", def.curioSlot()).withStyle(ChatFormatting.GRAY)); }
    }

    private static void firework(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.getItem() instanceof FireworkStarItem) { return; }
        FireworkExplosion explosion = stack.get(DataComponents.FIREWORK_EXPLOSION);
        if (explosion != null) { explosion.addToTooltip(event.getContext(), event.getToolTip()::add, event.getFlags()); }
    }

    private static void diet(ItemStack stack, List<Component> tooltip) {
        if (Config.content.vanillaClients() || !ContentDiet.tooltip() || ClientDiet.waiting() || ContentDiet.inedible(stack)) { return; }
        String kind = ContentDiet.counted(stack);
        if (kind.isEmpty()) { tooltip.add(Component.translatable("rdpl.diet.tooltip.ignored").withStyle(ChatFormatting.GRAY)); }
        else if (ClientDiet.ate(kind)) { tooltip.add(Component.translatable("rdpl.diet.tooltip.eaten").withStyle(ChatFormatting.GREEN)); }
        else { tooltip.add(Component.translatable("rdpl.diet.tooltip.new").withStyle(ChatFormatting.YELLOW)); }
    }

    private static final int WATER_CACHE_TICKS = 20;
    private static BlockPos waterPos;
    private static Block waterBlock;
    private static int waterKind;
    private static long waterTime;
    private static ContentGrowWater.Status waterFound = ContentGrowWater.Status.NONE;

    private static boolean plant(Block block) { return block instanceof CropBlock || block instanceof StemBlock || block instanceof NetherWartBlock || ContentGrowWater.sapling(block); }

    private static String scaled(float scale) { return scale == Math.rint(scale) ? String.valueOf((int) scale) : String.valueOf(scale); }

    private static ContentGrowWater.Status waterStatus(Player player, BlockPos pos, GrowSwitchDef here, Block block, int kind) {
        long time = player.level().getGameTime();
        if (!pos.equals(waterPos) || block != waterBlock || kind != waterKind || time < waterTime || time - waterTime >= WATER_CACHE_TICKS) {
            waterPos = pos;
            waterBlock = block;
            waterKind = kind;
            waterTime = time;
            waterFound = ContentGrowWater.status(player.level(), pos, block, kind, here);
        }
        return waterFound;
    }

    private static void water(Player player, BlockPos pos, GrowSwitchDef here, Block block, int kind, List<Component> tooltip) {
        WaterDef water = here.water();
        if (water == null) { return; }
        ContentGrowWater.Status status = waterStatus(player, pos, here, block, kind);
        if (status == ContentGrowWater.Status.FOUND) { tooltip.add(Component.translatable("rdpl.tooltip.fertility.water.found").withStyle(ChatFormatting.GRAY)); }
        else if (status == ContentGrowWater.Status.WAIVED) { tooltip.add(Component.translatable("rdpl.tooltip.fertility.water.waived").withStyle(ChatFormatting.GRAY)); }
        else if (status == ContentGrowWater.Status.MISSING && water.breaks) { tooltip.add(Component.translatable("rdpl.tooltip.fertility.water.breaks", water.within).withStyle(ChatFormatting.GRAY)); }
        else if (status == ContentGrowWater.Status.MISSING) { tooltip.add(Component.translatable("rdpl.tooltip.fertility.water.missing", water.within, scaled(here.scale(kind, block) * water.scale)).withStyle(ChatFormatting.GRAY)); }
    }

    private static void fertility(ItemStack stack, List<Component> tooltip) {
        Player player = Minecraft.getInstance().player;
        if (Config.content.vanillaClients() || player == null || stack.isEmpty()) { return; }
        Block block = Block.byItem(stack.getItem());
        if (!plant(block)) { return; }
        BlockPos pos = player.blockPosition();
        GrowSwitchDef here = ContentEnvironments.growth(player.level(), pos);
        if (here.tooltip() == GrowSwitchDef.TOOLTIP_OFF) { return; }
        int kind = ContentGrowWater.kindOf(block);
        tooltip.add(Component.translatable("rdpl.tooltip.fertility", scaled(here.scale(kind, block))).withStyle(ChatFormatting.GRAY));
        water(player, pos, here, block, kind, tooltip);
        ResourceLocation dimension = player.level().dimension().location();
        SeasonState seasons = here.tooltip() == GrowSwitchDef.TOOLTIP_YEAR ? ContentSeasons.state(dimension) : null;
        if (seasons == null) { return; }
        for (String name : seasons.names()) {
            tooltip.add(Component.translatable("rdpl.tooltip.fertility.season", name.substring(0, 1).toUpperCase(Locale.ROOT) + name.substring(1), scaled(ContentEnvironments.growthOf(dimension, name).scale(kind, block))).withStyle(ChatFormatting.GRAY));
        }
    }

    private static void soulbound(ItemStack stack, List<Component> tooltip) {
        ClientLevel level = Minecraft.getInstance().level;
        if (Config.content.vanillaClients() || stack.isEmpty() || level == null) { return; }
        for (String line : ContentSoulbound.tooltips(level.registryAccess(), stack, Minecraft.getInstance().player)) { tooltip.add(text(line)); }
    }

    private static void locks(ItemStack stack, List<Component> tooltip) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (Config.content.vanillaClients() || player == null || stack.isEmpty()) { return; }
        for (String line : ContentItemLocks.tooltips(stack, player)) { tooltip.add(text(line)); }
        for (String line : RecipeLocks.tooltips(stack, player)) { tooltip.add(text(line)); }
    }

    public static void onTooltip(ItemTooltipEvent event) {
        weight(event.getItemStack(), event.getToolTip());
        kept(event.getItemStack(), event.getToolTip());
        container(event.getItemStack(), event.getToolTip());
        firework(event);
        diet(event.getItemStack(), event.getToolTip());
        fertility(event.getItemStack(), event.getToolTip());
        soulbound(event.getItemStack(), event.getToolTip());
        locks(event.getItemStack(), event.getToolTip());
        lines(event);
        affixes(event.getItemStack(), event.getToolTip());
    }

    private static void affixes(ItemStack stack, List<Component> tooltip) {
        CompoundTag mark = ContentAffixes.mark(stack);
        if (mark == null) { return; }
        ListTag affixes = mark.getList(ContentAffixes.AFFIXES, Tag.TAG_COMPOUND);
        for (int at = 0; at < affixes.size(); at++) {
            String name = affixes.getCompound(at).getString(ContentAffixes.NAME);
            if (!name.isEmpty()) { tooltip.add(text(name)); }
        }
        ListTag sockets = mark.getList(ContentAffixes.SOCKETS, Tag.TAG_COMPOUND);
        for (int at = 0; at < sockets.size(); at++) {
            CompoundTag socket = sockets.getCompound(at);
            if (socket.getString(ContentAffixes.GEM).isEmpty()) { tooltip.add(text("rdpl.socket.empty")); }
            else { tooltip.add(Component.translatable("rdpl.socket.filled", gemName(socket)).withStyle(ChatFormatting.GRAY)); }
        }
    }

    private static String gemName(CompoundTag socket) {
        String name = socket.getString(ContentAffixes.NAME);
        if (!name.isEmpty()) { return translated(name); }
        Item gem = ContentStacks.item(ResourceLocation.tryParse(socket.getString(ContentAffixes.GEM)));
        return gem == null ? socket.getString(ContentAffixes.GEM) : new ItemStack(gem).getHoverName().getString();
    }

    private static void lines(ItemTooltipEvent event) {
        if (ContentTooltips.none()) { return; }
        ItemStack stack = event.getItemStack();
        List<Component> tooltip = event.getToolTip();
        describe(stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY), stack, tooltip);
        describe(stack.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY), stack, tooltip);
        for (ContentTooltips.Rule rule : ContentTooltips.forItem(stack)) {
            if (!rule.trims() && shown(rule)) { place(tooltip, rule, stack, 1, tooltip.size()); }
        }
    }

    public static void onTooltipLast(ItemTooltipEvent event) {
        if (ContentTooltips.none()) { return; }
        ItemStack stack = event.getItemStack();
        List<Component> tooltip = event.getToolTip();
        for (ContentTooltips.Rule rule : ContentTooltips.forItem(stack)) {
            if (rule.trims() && shown(rule) && trim(tooltip, rule, stack)) { place(tooltip, rule, stack, 1, tooltip.size()); }
        }
    }

    private static boolean trim(List<Component> tooltip, ContentTooltips.Rule rule, ItemStack stack) {
        if (rule.clear && tooltip.size() > 1) { tooltip.subList(1, tooltip.size()).clear(); }
        Pattern regex = rule.regex;
        if (regex == null) { return true; }
        int first = -1;
        for (int at = tooltip.size() - 1; at > 0; at--) {
            if (regex.matcher(ChatFormatting.stripFormatting(tooltip.get(at).getString())).find()) {
                tooltip.remove(at);
                first = at;
            }
        }
        if (!rule.replace) { return true; }
        if (first < 0) { return false; }
        for (ContentTooltips.Line line : rule.lines) { tooltip.add(first++, line(line, stack)); }
        return false;
    }
}
