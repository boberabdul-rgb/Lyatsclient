package com.lyats.lyatsclient.components;

import com.lyats.lyatsclient.module.Module;
import com.lyats.lyatsclient.ui.UIUtils;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public class ModuleComponent {
    public Module module;
    public int x, y, width, height;

    public ModuleComponent(Module module, int x, int y, int width, int height) {
        this.module = module;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void render(DrawContext context, TextRenderer tr, double mx, double my) {
        boolean hovered = mx >= x && mx <= x + width && my >= y && my <= y + height;
        
        // Колір фону картки (світлішає при наведенні)
        int bgColor = hovered ? 0xFF2A2A42 : 0xFF1E1E2F; 
        
        // Малюємо картку
        UIUtils.drawRoundedRect(context, x, y, width, height, 8, bgColor);

        // Якщо модуль увімкнений (toggled = true), текст стає фіолетовим, інакше білим
        int textColor = module.toggled ? UIUtils.ACCENT_COLOR : UIUtils.TEXT_COLOR;
        
        // Малюємо текст по центру картки по вертикалі
        UIUtils.drawPixelText(context, tr, module.name, x + 15, y + (height / 2) - 4, textColor);
    }

    public boolean checkSettingsClick(double mx, double my) {
        // Тепер будь-який клік по цій плашці повертає true (щоб відкрити налаштування)
        return mx >= x && mx <= x + width && my >= y && my <= y + height;
    }
}