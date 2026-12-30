package net.lozen.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class LozenMenuScreen extends Screen {
    private boolean showHud = true;
    private int hudScale = 100;

    public LozenMenuScreen() {
        super(Text.literal("Lozen_V1 | PvP Client"));
    }

    @Override
    protected void init() {
        int cx = width / 2;
        int top = height / 2 - 55;
        addDrawableChild(ButtonWidget.builder(Text.literal("HUD: " + (showHud ? "ON" : "OFF")), b -> {
            showHud = !showHud;
            b.setMessage(Text.literal("HUD: " + (showHud ? "ON" : "OFF")));
        }).dimensions(cx - 90, top, 180, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("HUD Scale: " + hudScale + "%"), b -> {
            hudScale = hudScale >= 125 ? 75 : hudScale + 25;
            b.setMessage(Text.literal("HUD Scale: " + hudScale + "%"));
        }).dimensions(cx - 90, top + 25, 180, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> close())
                .dimensions(cx - 90, top + 55, 180, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.fill(width / 2 - 105, height / 2 - 80, width / 2 + 105, height / 2 + 95, 0xE0101420);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("LOZEN_V1"), width / 2, height / 2 - 72, 0x55DDFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("PvP • FPS • HUD Settings"), width / 2, height / 2 - 60, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }
}
