package com.izofar.takesapillage.client.gui;

import com.izofar.takesapillage.TakesAPillage;
import com.izofar.takesapillage.config.ModConfig;
import java.util.function.DoubleConsumer;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.OptionsList;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

/** Edits {@link ModConfig}; opened from the mod list (Forge) or from Mod Menu (Fabric). Saves when closed. */
public class ConfigScreen extends Screen {

    private static final int TITLE_HEIGHT = 8;
    private static final int OPTIONS_LIST_TOP_HEIGHT = 24;
    private static final int OPTIONS_LIST_BOTTOM_OFFSET = 32;
    private static final int OPTIONS_LIST_ITEM_HEIGHT = 25;
    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int DONE_BUTTON_TOP_OFFSET = 26;

    private final Screen parentScreen;
    private OptionsList optionsList;

    public ConfigScreen(Screen parentScreen) {
        super(Component.translatable(TakesAPillage.MODID + ".configGui.title"));
        this.parentScreen = parentScreen;
    }

    @Override
    protected void init() {
        this.optionsList = new OptionsList(this.minecraft, this.width, this.height, OPTIONS_LIST_TOP_HEIGHT, this.height - OPTIONS_LIST_BOTTOM_OFFSET, OPTIONS_LIST_ITEM_HEIGHT);
        this.optionsList.addBig(OptionInstance.createBoolean(key("replaceIronGolems"), ModConfig.replaceIronGolems, value -> ModConfig.replaceIronGolems = value));
        this.optionsList.addBig(rateSlider("peacefulGolemRate", ModConfig.peacefulReplacementRate, value -> ModConfig.peacefulReplacementRate = value));
        this.optionsList.addBig(rateSlider("easyGolemRate", ModConfig.easyReplacementRate, value -> ModConfig.easyReplacementRate = value));
        this.optionsList.addBig(rateSlider("normalGolemRate", ModConfig.normalReplacementRate, value -> ModConfig.normalReplacementRate = value));
        this.optionsList.addBig(rateSlider("hardGolemRate", ModConfig.hardReplacementRate, value -> ModConfig.hardReplacementRate = value));
        this.optionsList.addBig(OptionInstance.createBoolean(key("removeBadOmen"), ModConfig.milkRemovesBadOmen, value -> ModConfig.milkRemovesBadOmen = value));
        this.optionsList.addBig(OptionInstance.createBoolean(key("pillageSiegesOccur"), ModConfig.pillageSieges, value -> ModConfig.pillageSieges = value));
        this.optionsList.addBig(OptionInstance.createBoolean(key("warbandPatrols"), ModConfig.warbandPatrols, value -> ModConfig.warbandPatrols = value));
        this.addWidget(this.optionsList);
        this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
                .bounds((this.width - BUTTON_WIDTH) / 2, this.height - DONE_BUTTON_TOP_OFFSET, BUTTON_WIDTH, BUTTON_HEIGHT)
                .build());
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

    @Override
    public void onClose() {
        ModConfig.save();
        this.minecraft.setScreen(this.parentScreen);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics);
        this.optionsList.render(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, TITLE_HEIGHT, 0xFFFFFF);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }
}
