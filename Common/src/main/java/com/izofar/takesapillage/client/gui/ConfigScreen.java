package com.izofar.takesapillage.client.gui;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.config.ModConfig;
import java.util.function.DoubleConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;

/** Edits {@link ModConfig}; opened from the mod list (NeoForge, Forge) or from Mod Menu (Fabric). Saves when closed. */
public class ConfigScreen extends OptionsSubScreen {

    public ConfigScreen(Screen parentScreen) {
        super(parentScreen, Minecraft.getInstance().options, Component.translatable(TakesAPillage.MODID + ".configGui.title"));
    }

    @Override
    protected void addOptions() {
        this.list.addBig(OptionInstance.createBoolean(key("replaceIronGolems"), ModConfig.replaceIronGolems, value -> ModConfig.replaceIronGolems = value));
        this.list.addBig(rateSlider("peacefulGolemRate", ModConfig.peacefulReplacementRate, value -> ModConfig.peacefulReplacementRate = value));
        this.list.addBig(rateSlider("easyGolemRate", ModConfig.easyReplacementRate, value -> ModConfig.easyReplacementRate = value));
        this.list.addBig(rateSlider("normalGolemRate", ModConfig.normalReplacementRate, value -> ModConfig.normalReplacementRate = value));
        this.list.addBig(rateSlider("hardGolemRate", ModConfig.hardReplacementRate, value -> ModConfig.hardReplacementRate = value));
        this.list.addBig(OptionInstance.createBoolean(key("removeBadOmen"), ModConfig.milkRemovesBadOmen, value -> ModConfig.milkRemovesBadOmen = value));
        this.list.addBig(OptionInstance.createBoolean(key("pillageSiegesOccur"), ModConfig.pillageSieges, value -> ModConfig.pillageSieges = value));
        this.list.addBig(OptionInstance.createBoolean(key("warbandPatrols"), ModConfig.warbandPatrols, value -> ModConfig.warbandPatrols = value));
    }

    private static String key(String option) {
        return TakesAPillage.MODID + ".configGui." + option + ".title";
    }

    /** A 0-100% slider over a 0.0-1.0 rate. */
    private static OptionInstance<Integer> rateSlider(String option, double initialRate, DoubleConsumer setter) {
        return new OptionInstance<>(
                key(option),
                OptionInstance.noTooltip(),
                (caption, percent) -> Options.genericValueLabel(caption, Component.literal(percent + "%")),
                new OptionInstance.IntRange(0, 100),
                (int) Math.round(initialRate * 100.0D),
                percent -> setter.accept(percent / 100.0D));
    }

    /** Runs however the screen is left (Done, Escape, or another screen replacing it). */
    @Override
    public void removed() {
        super.removed();
        ModConfig.save();
    }
}
