package com.lyats.lyatsclient.components;

import com.lyats.lyatsclient.ui.UIUtils;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public class SliderComponent {
    public String name;
    public double min, max, value;
    public int x, y, width, height;
    private boolean dragging = false;

    public SliderComponent(String name, double min, double max, double defaultValue, int width, int height) {
        this.name = name;
        this.min = min;
        this.max = max;
        this.value = defaultValue;
        this.width = width;
        this.height = height;
    }

    public void render(DrawContext context, TextRenderer tr, int x, int y, double mx, double my) {
        this.x = x;
        this.y = y;

        // Малюємо назву налаштування та його поточне значення
        String renderText = name + ": " + String.format("%.1f", value);
        UIUtils.drawPixelText(context, tr, renderText, x, y, UIUtils.TEXT_COLOR);

        // Лінія-трек слайдера (сіра смужка)
        int sliderY = y + 14;
        int sliderWidth = width;
        int sliderHeight = 4;
        context.fill(x, sliderY, x + sliderWidth, sliderY + sliderHeight, 0xFF374151);

        // Рахуємо відсоток заповнення для повзунка
        double sliderPercent = (value - min) / (max - min);
        int knobWidth = 10;
        int knobHeight = 10;
        int knobX = x + (int) (sliderPercent * (sliderWidth - knobWidth));
        int knobY = sliderY - 3;

        // Логіка перетягування мишкою
        if (dragging) {
            double diff = mx - x;
            double percent = diff / sliderWidth;
            if (percent < 0) percent = 0;
            if (percent > 1) percent = 1;
            value = min + percent * (max - min);
        }

        // Малюємо фіолетовий круглий повзунок
        UIUtils.drawRoundedRect(context, knobX, knobY, knobWidth, knobHeight, 5, UIUtils.ACCENT_COLOR);
    }

    public boolean mouseClicked(double mx, double my, int button) {
        int sliderY = y + 14;
        // Перевіряємо, чи клікнув користувач в область смужки слайдера
        if (mx >= x && mx <= x + width && my >= sliderY - 4 && my <= sliderY + 8) {
            dragging = true;
            return true;
        }
        return false;
    }

    public void mouseReleased(double mx, double my, int button) {
        dragging = false; // Перестаємо тягнути, коли відпустили кнопку миші
    }
}