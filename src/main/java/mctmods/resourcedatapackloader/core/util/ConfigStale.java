package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.core.MCTMixin;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Configuration;

public final class ConfigStale {
    private ConfigStale() {}

    public static void clean(Class<?> configClass) {
        try {
            Config annotation = configClass.getAnnotation(Config.class);
            Configuration cfg = managed(annotation.modid(), annotation.name());
            if (cfg == null) { return; }
            Map<String, Set<String>> declared = new HashMap<>();
            walk(configClass, annotation.category(), null, declared);
            List<String[]> staleKeys = new ArrayList<>();
            List<String> staleCategories = new ArrayList<>();
            for (String name : new TreeSet<>(cfg.getCategoryNames())) {
                Set<String> keys = declared.get(name);
                ConfigCategory category = cfg.getCategory(name);
                if (keys == null) { staleCategories.add(name); }
                for (String key : new TreeSet<>(category.getValues().keySet())) {
                    if (keys == null || !keys.contains(key)) { staleKeys.add(new String[]{name, key}); }
                }
            }
            if (staleKeys.isEmpty() && staleCategories.isEmpty()) { return; }
            File file = cfg.getConfigFile();
            File backup = new File(file.getPath() + ".bak");
            if (backup.exists()) { backup = new File(file.getPath() + "." + new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date()) + ".bak"); }
            Files.copy(file.toPath(), backup.toPath(), StandardCopyOption.REPLACE_EXISTING);
            List<String> named = new ArrayList<>();
            for (String[] stale : staleKeys) {
                named.add(stale[0] + "." + stale[1]);
                if (cfg.hasCategory(stale[0])) { cfg.getCategory(stale[0]).remove(stale[1]); }
            }
            for (String name : staleCategories) {
                if (cfg.hasCategory(name)) { cfg.removeCategory(cfg.getCategory(name)); }
            }
            cfg.save();
            ContentLog.LOGGER.info("Removed {} keys and {} categories from {} that the mod no longer declares, a copy is kept as {}: {}", staleKeys.size(), staleCategories.size(), file.getName(), backup.getName(), String.join(", ", named));
        }
        catch (IOException | ReflectiveOperationException | RuntimeException failed) { MCTMixin.LOGGER.warn("Could not remove stale keys from the config file: {}", failed.toString()); }
    }

    private static Configuration managed(String modid, String name) throws ReflectiveOperationException {
        Method lookup = ConfigManager.class.getDeclaredMethod("getConfiguration", String.class, String.class);
        lookup.setAccessible(true);
        return (Configuration) lookup.invoke(null, modid, name);
    }

    private static void walk(Class<?> owner, String category, Object instance, Map<String, Set<String>> declared) throws IllegalAccessException {
        declared.computeIfAbsent(category, name -> new TreeSet<>());
        for (int dot = category.indexOf('.'); dot > 0; dot = category.indexOf('.', dot + 1)) { declared.computeIfAbsent(category.substring(0, dot), name -> new TreeSet<>()); }
        for (Field field : owner.getDeclaredFields()) {
            if (!Modifier.isPublic(field.getModifiers()) || Modifier.isStatic(field.getModifiers()) != (instance == null) || field.isAnnotationPresent(Config.Ignore.class)) { continue; }
            String name = field.isAnnotationPresent(Config.Name.class) ? field.getAnnotation(Config.Name.class).value() : field.getName();
            if (isProperty(field.getType())) {
                declared.get(category).add(name);
                continue;
            }
            field.setAccessible(true);
            walk(field.getType(), (category.isEmpty() ? "" : category + ".") + name.toLowerCase(Locale.ENGLISH), field.get(instance), declared);
        }
    }

    private static boolean isProperty(Class<?> type) {
        return type.isPrimitive() || type.isArray() || type.isEnum() || type == String.class || type == Boolean.class || type == Character.class || Number.class.isAssignableFrom(type) || Map.class.isAssignableFrom(type);
    }
}
