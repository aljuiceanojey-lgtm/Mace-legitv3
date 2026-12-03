package com.mace.gui;

import com.mace.config.ModConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MaceMenuScreen extends Screen {

    public MaceMenuScreen() {
        super(Text.literal("Mace Legit Menu"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 40;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Mace Legit: " + (ModConfig.maceLegit ? "§a[ON]" : "§c[OFF]")),
                btn -> {
                    ModConfig.maceLegit = !ModConfig.maceLegit;
                    btn.setMessage(Text.literal("Mace Legit: " + (ModConfig.maceLegit ? "§a[ON]" : "§c[OFF]")));
                }).dimensions(x, y, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Target Mobs: " + (ModConfig.targetMobs ? "§a[ON]" : "§c[OFF]")),
                btn -> {
                    ModConfig.targetMobs = !ModConfig.targetMobs;
                    btn.setMessage(Text.literal("Target Mobs: " + (ModConfig.targetMobs ? "§a[ON]" : "§c[OFF]")));
                }).dimensions(x, y + 25, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Target Players: " + (ModConfig.targetPlayers ? "§a[ON]" : "§c[OFF]")),
                btn -> {
                    ModConfig.targetPlayers = !ModConfig.targetPlayers;
                    btn.setMessage(Text.literal("Target Players: " + (ModConfig.targetPlayers ? "§a[ON]" : "§c[OFF]")));
                }).dimensions(x, y + 50, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, "§6§lMace Settings", this.width / 2, 20, 0xFFFFFF);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
