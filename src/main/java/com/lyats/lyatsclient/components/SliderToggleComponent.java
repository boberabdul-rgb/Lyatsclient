package com.lyats.lyatsclient.components;

import com.lyats.lyatsclient.ui.UIUtils;
import net.minecraft.client.gui.DrawContext;

public class SliderToggleComponent {
    public int x, y, width, height;
    public boolean toggled = true;

    public SliderToggleComponent(int x, int y, int width, int height, boolean mainToggle) {
        this.x = x; this.y = y;
        // Модульні тогли менші, головний — більший
        this.width = mainToggle ? 36 : 28;
        this.height = mainToggle ? 18 : 14;
    }

    public void render(DrawContext context) {
        // Колір фону тогла
        int bgColor = toggled ? UIUtils.ACCENT_COLOR : 0xFF374151;
        
        // Малюємо "капсулу" фону (радіус = половина висоти)
        UIUtils.drawRoundedRect(context, x, y, width, height, height / 2, bgColor);

        // Білий кружечок (повзунок)
        int knobSize = height - 4;
        int knobX = toggled ? (x + width - knobSize - 2) : (x + 2);
        
        UIUtils.drawRoundedRect(context, knobX, y + 2, knobSize, knobSize, knobSize / 2, 0xFFFFFFFF);
    }

    public boolean mouseClicked(double mx, double my) {
        if (mx >= x && mx <= x + width && my >= y && my <= y + height) {
            toggled = !toggled;
            return true;
        }
        return false;
    }
}