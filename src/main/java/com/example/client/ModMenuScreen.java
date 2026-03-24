package com.example.client;

import com.example.ModModules;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ModMenuScreen extends Screen {

    public ModMenuScreen() {
        super(Text.literal("Mod Toggle Menu"));
    }

    @Override
    protected void init() {
        int buttonWidth = 200;
        int buttonHeight = 20;
        int startX = (this.width - buttonWidth) / 2;
        int startY = 20;
        int spacing = 24; // 20px height + 4px gap

        // Slot 1: Double Jump Module
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal(ModModules.DOUBLE_JUMP.getName() + ": " + (ModModules.DOUBLE_JUMP.isEnabled() ? "ON" : "OFF")),
                (button) -> {
                    ModModules.DOUBLE_JUMP.toggle();
                    // Update button text immediately upon clicking
                    button.setMessage(Text.literal(ModModules.DOUBLE_JUMP.getName() + ": " + (ModModules.DOUBLE_JUMP.isEnabled() ? "ON" : "OFF")));
                }
        ).dimensions(startX, startY, buttonWidth, buttonHeight).build());

        // Slots 2 through 10: Placeholders
        for (int i = 1; i < 10; i++) {
            this.addDrawableChild(ButtonWidget.builder(
                    Text.literal("Empty Slot " + (i + 1)),
                    (button) -> { /* Do nothing for now */ }
            ).dimensions(startX, startY + (i * spacing), buttonWidth, buttonHeight).build());
        }
    }
}