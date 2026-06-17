package com.lyats.lyatsclient.components;

import com.lyats.lyatsclient.ui.UIUtils;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import java.util.ArrayList;
import java.util.List;

public class Panel {
    public int x, y, width, height;
    public String title;
    public SliderToggleComponent mainToggle;
    public List<ModuleComponent> modules = new ArrayList<>();
    public List<HotKeyComponent> hotKeys = new ArrayList<>();
    public List<SliderComponent> sliders = new ArrayList<>();
    public boolean showHotKeys = false;

    public Panel(int x, int y, int width, int height, String title, boolean hasMainToggle) {
        this.x = x; this.y = y; this.width = width; this.height = height; this.title = title;
        if (hasMainToggle) {
            // Створюємо кнопку вмикання
            this.mainToggle = new SliderToggleComponent(x + 25, y + 40, 60, 20, true);
        }
    }

    public void render(DrawContext context, TextRenderer tr, double mx, double my) {
        UIUtils.drawRoundedRect(context, x, y, width, height, 20, UIUtils.PANELS_BG_COLOR);
        UIUtils.drawPixelText(context, tr, title, x + 25, y + 20, UIUtils.TEXT_COLOR);

        // Якщо це налаштування, малюємо кнопку ON/OFF (mainToggle)
        if (mainToggle != null) {
            // Текст біля кнопки
            UIUtils.drawPixelText(context, tr, "Status:", x + 25, y + 30, UIUtils.TEXT_COLOR);
            mainToggle.render(context);
        }

        int spacing = 38; 
        int currentY = y + 65;
        int cardWidth = modules.isEmpty() ? 220 : modules.get(0).width;
        int column1X = x + 35;
        int column2X = x + width - cardWidth - 35;

        for (int i = 0; i < modules.size(); i++) {
            ModuleComponent module = modules.get(i);
            module.x = (i % 2 == 0) ? column1X : column2X;
            module.y = currentY;
            module.render(context, tr, mx, my); 
            if (i % 2 != 0 || i == modules.size() - 1) currentY += spacing;
        }

        int currentSliderY = y + 70;
        for (SliderComponent slider : sliders) {
            slider.render(context, tr, x + 35, currentSliderY, mx, my);
            currentSliderY += 45;
        }

        if (showHotKeys) {
            int hotKeyY = y + 40;
            for (HotKeyComponent hotKey : hotKeys) {
                hotKey.x = x + 15;
                hotKey.y = hotKeyY;
                hotKey.render(context, tr);
                hotKeyY += 16;
            }
        }
    }
    // ... решта методів без змін
    public ModuleComponent mouseClicked(double mx, double my, int button) {
        for (SliderComponent slider : sliders) slider.mouseClicked(mx, my, button);
        for (ModuleComponent module : modules) if (module.checkSettingsClick(mx, my)) return module;
        return null;
    }
}