package com.izofar.takesapillage.config;

import com.izofar.takesapillage.TakesAPillage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;

/**
 * The mod's settings, shared by every loader. They are kept in {@code config/takesapillage-common.toml}, the file the
 * Forge-only versions used, so existing settings carry over: the old keys are still read, and the file is rewritten
 * with the current keys on load.
 */
public final class ModConfig {
    private static final String FILE_NAME = TakesAPillage.MODID + "-common.toml";

    public static volatile boolean replaceIronGolems = true;
    public static volatile double peacefulReplacementRate = 0.0D;
    public static volatile double easyReplacementRate = 0.2D;
    public static volatile double normalReplacementRate = 0.5D;
    public static volatile double hardReplacementRate = 1.0D;
    public static volatile boolean milkRemovesBadOmen = false;
    public static volatile boolean pillageSieges = true;
    public static volatile boolean warbandPatrols = true;

    /** Keys written by the Forge config of versions before 1.1.0. */
    private static final Map<String, String> LEGACY_KEYS = Map.of(
            "Replace Iron Golems", "replace_iron_golems",
            "Peaceful Replacement Rate", "peaceful_replacement_rate",
            "Easy Replacement Rate", "easy_replacement_rate",
            "Normal Replacement Rate", "normal_replacement_rate",
            "Hard Replacement Rate", "hard_replacement_rate",
            "Milk Removes Bad Omen", "milk_removes_bad_omen",
            "Enable Pillage Sieges", "pillage_sieges");

    private static Path file;

    private ModConfig() {}

    public static double getReplacementRate(Difficulty difficulty) {
        return switch (difficulty) {
            case PEACEFUL -> peacefulReplacementRate;
            case EASY -> easyReplacementRate;
            case NORMAL -> normalReplacementRate;
            case HARD -> hardReplacementRate;
        };
    }

    public static void load(Path configDirectory) {
        file = configDirectory.resolve(FILE_NAME);
        if (Files.isRegularFile(file)) {
            try {
                Map<String, String> values = parse(Files.readAllLines(file, StandardCharsets.UTF_8));
                replaceIronGolems = readBoolean(values, "replace_iron_golems", replaceIronGolems);
                peacefulReplacementRate = readRate(values, "peaceful_replacement_rate", peacefulReplacementRate);
                easyReplacementRate = readRate(values, "easy_replacement_rate", easyReplacementRate);
                normalReplacementRate = readRate(values, "normal_replacement_rate", normalReplacementRate);
                hardReplacementRate = readRate(values, "hard_replacement_rate", hardReplacementRate);
                milkRemovesBadOmen = readBoolean(values, "milk_removes_bad_omen", milkRemovesBadOmen);
                pillageSieges = readBoolean(values, "pillage_sieges", pillageSieges);
                warbandPatrols = readBoolean(values, "warband_patrols", warbandPatrols);
            } catch (IOException exception) {
                TakesAPillage.LOGGER.error("Could not read {}, using the default settings", file, exception);
            }
        }
        save();
    }

    public static void save() {
        if (file == null) {
            return;
        }
        String contents = String.join("\n",
                "# It Takes a Pillage settings",
                "",
                "# Replace iron golems summoned by villagers or generated in villages with clay golems",
                "replace_iron_golems = " + replaceIronGolems,
                "",
                "# Chance, from 0.0 to 1.0, that such an iron golem becomes a clay golem, for each difficulty",
                "peaceful_replacement_rate = " + peacefulReplacementRate,
                "easy_replacement_rate = " + easyReplacementRate,
                "normal_replacement_rate = " + normalReplacementRate,
                "hard_replacement_rate = " + hardReplacementRate,
                "",
                "# Drinking milk also removes Bad Omen",
                "milk_removes_bad_omen = " + milkRemovesBadOmen,
                "",
                "# Bands of illagers may besiege villages at night",
                "pillage_sieges = " + pillageSieges,
                "",
                "# Warbands of the mod's illagers, led by mounted legioners, patrol like pillager patrols",
                "warband_patrols = " + warbandPatrols,
                "");
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, contents, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            TakesAPillage.LOGGER.error("Could not write {}", file, exception);
        }
    }

    /** Reads {@code key = value} lines; section headers, comments and blank lines are skipped. */
    private static Map<String, String> parse(List<String> lines) {
        Map<String, String> values = new HashMap<>();
        for (String line : lines) {
            String trimmed = line.trim();
            int separator = trimmed.indexOf('=');
            if (trimmed.isEmpty() || trimmed.startsWith("#") || trimmed.startsWith("[") || separator < 0) {
                continue;
            }
            String key = unquote(trimmed.substring(0, separator).trim());
            String value = trimmed.substring(separator + 1).trim();
            int comment = value.indexOf('#');
            if (comment >= 0) {
                value = value.substring(0, comment).trim();
            }
            values.put(LEGACY_KEYS.getOrDefault(key, key), value);
        }
        return values;
    }

    private static String unquote(String key) {
        return key.length() >= 2 && key.startsWith("\"") && key.endsWith("\"") ? key.substring(1, key.length() - 1) : key;
    }

    private static boolean readBoolean(Map<String, String> values, String key, boolean fallback) {
        String value = values.get(key);
        if ("true".equalsIgnoreCase(value) || "false".equalsIgnoreCase(value)) {
            return Boolean.parseBoolean(value);
        }
        if (value != null) {
            TakesAPillage.LOGGER.warn("Invalid value '{}' for {} in {}, using {}", value, key, FILE_NAME, fallback);
        }
        return fallback;
    }

    private static double readRate(Map<String, String> values, String key, double fallback) {
        String value = values.get(key);
        if (value == null) {
            return fallback;
        }
        try {
            return Mth.clamp(Double.parseDouble(value), 0.0D, 1.0D);
        } catch (NumberFormatException exception) {
            TakesAPillage.LOGGER.warn("Invalid value '{}' for {} in {}, using {}", value, key, FILE_NAME, fallback);
            return fallback;
        }
    }
}
