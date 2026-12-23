package com.pulsefree;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class PulseFreeScreen extends Screen {
    private final Screen parent;
    private int page = 0;

    private static final String[][] FEATURES = {
            {"Target ESP", "Highlight the selected target visually"},
            {"Hit Particles", "Client-side hit particle effects"},
            {"Damage Numbers", "Show visual damage values"},
            {"Trails", "Add cosmetic movement trails"},
            {"Hit Bubble", "Show a visual hit bubble"},
            {"Custom Crosshair", "Customize the crosshair"},
            {"Fullbright", "Increase world brightness"},
            {"World Particles", "Cosmetic world particles"},
            {"China Hat", "Cosmetic third-person hat"},
            {"Jump Circles", "Cosmetic landing circles"},
            {"Armor HUD", "Display armor information"},
            {"Cooldown HUD", "Display cooldown information"},
            {"Target HUD", "Display target information"},
            {"Watermark", "Show a small PulseFree watermark"}
    };

    public PulseFreeScreen(Screen parent) {
        super(Component.literal("PulseFree"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        clearWidgets();
        int left = width / 2 - 150;
        int top = 70;
        int start = page * 7;
        int end = Math.min(start + 7, FEATURES.length);

        for (int i = start; i < end; i++) {
            int row = i - start;
            addRenderableWidget(Button.builder(
                    Component.literal(FEATURES[i][0] + "  OFF"),
                    b -> b.setMessage(Component.literal(FEATURES[i][0] + "  ON"))
            ).bounds(left, top + row * 30, 300, 24).build());
        }

        if (page > 0) {
            addRenderableWidget(Button.builder(Component.literal("< Previous"), b -> { page--; init(); })
                    .bounds(left, 290, 145, 24).build());
        }
        if ((page + 1) * 7 < FEATURES.length) {
            addRenderableWidget(Button.builder(Component.literal("Next >"), b -> { page++; init(); })
                    .bounds(left + 155, 290, 145, 24).build());
        }
        addRenderableWidget(Button.builder(Component.literal("Close"), b -> onClose())
                .bounds(left, 325, 300, 24).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(font, "PulseFree", width / 2, 30, 0xFFFFFF);
        graphics.drawCenteredString(font, "Visuals / HUD", width / 2, 48, 0xAFAFAF);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public void onClose() {
        Minecraft.getInstance().setScreen(parent);
    }
}
