package com.lyats.lyatsclient.module.impl;

import com.lyats.lyatsclient.module.Module;
import net.minecraft.client.gui.DrawContext;

public class CrosshairIndicator extends Module {
    public CrosshairIndicator() { super("CrosshairIndicator"); }
    
    // Додали метод render, який викликається в HudRenderer
    public void render(DrawContext context, int width, int height) {
        if (!toggled) return;
        
        int centerX = width / 2;
        int centerY = height / 2;
        
        // Малюємо простий хрестик посередині
        context.fill(centerX - 4, centerY - 1, centerX + 5, centerY + 2, 0xFFFFFFFF);
        context.fill(centerX - 1, centerY - 4, centerX + 2, centerY + 5, 0xFFFFFFFF);
    }
}