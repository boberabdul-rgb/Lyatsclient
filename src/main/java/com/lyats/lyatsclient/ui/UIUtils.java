package com.lyats.lyatsclient.ui;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public class UIUtils {
    public static final int PANELS_BG_COLOR = 0xEE141421; 
    public static final int TEXT_COLOR = 0xFFE5E7EB;
    
    // ПРИБРАЛИ FINAL! Тепер колір можна змінювати з налаштувань
    public static int ACCENT_COLOR = 0xFF8B5CF6; 

    public static void drawRoundedRect(DrawContext context, int x, int y, int width, int height, int radius, int color) {
        context.fill(x + radius, y, x + width - radius, y + height, color);
        context.fill(x, y + radius, x + radius, y + height - radius, color);
        context.fill(x + width - radius, y + radius, x + width, y + height - radius, color);

        for (int cx = 0; cx < radius; cx++) {
            for (int cy = 0; cy < radius; cy++) {
                if (cx * cx + cy * cy <= radius * radius) {
                    context.fill(x + width - radius + cx, y + height - radius + cy, x + width - radius + cx + 1, y + height - radius + cy + 1, color); 
                    context.fill(x + radius - cx - 1, y + height - radius + cy, x + radius - cx, y + height - radius + cy + 1, color); 
                    context.fill(x + width - radius + cx, y + radius - cy - 1, x + width - radius + cx + 1, y + radius - cy, color); 
                    context.fill(x + radius - cx - 1, y + radius - cy - 1, x + radius - cx, y + radius - cy, color); 
                }
            }
        }
    }

    public static void drawPixelText(DrawContext context, TextRenderer tr, String text, int x, int y, int color) {
        context.drawText(tr, text, x, y, color, true);
    }
}