package com.lyats.lyatsclient;

import com.lyats.lyatsclient.components.*;
import com.lyats.lyatsclient.module.Module;
import com.lyats.lyatsclient.module.ModuleManager;
import com.lyats.lyatsclient.ui.UIUtils;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class NanoBananaScreen extends Screen {
    public Panel visualsPanel;
    public Panel hotKeysPanel;
    public Panel settingsPanel = null; 
    public Module currentSettingsModule = null; 

    public NanoBananaScreen() {
        super(Text.literal("NanoBanana ClickGUI"));
    }

    @Override
    protected void init() {
        super.init();
        visualsPanel = new Panel((this.width - 550) / 2, (this.height - 350) / 2, 550, 350, "Visuals", false);
        for (Module m : ModuleManager.modules) {
            visualsPanel.modules.add(new ModuleComponent(m, 0, 0, 220, 28));
        }
        hotKeysPanel = new Panel(visualsPanel.x + 565, visualsPanel.y + 240, 120, 110, "Hot Keys", false);
        hotKeysPanel.showHotKeys = true;
        hotKeysPanel.hotKeys.add(new HotKeyComponent("GUI", "RSHIFT", 0, 0));
    }

    @Override
    public void render(DrawContext context, int mx, int my, float delta) {
        if (settingsPanel != null) {
            settingsPanel.mainToggle.toggled = currentSettingsModule.toggled;
            settingsPanel.render(context, this.textRenderer, mx, my);
            
            // Кнопка BACK (малюємо поверх панелі, щоб точно була видна)
            int backX = settingsPanel.x + settingsPanel.width - 70;
            int backY = settingsPanel.y + 15;
            boolean hovered = mx >= backX && mx <= backX + 50 && my >= backY && my <= backY + 20;
            UIUtils.drawRoundedRect(context, backX, backY, 50, 20, 8, hovered ? UIUtils.ACCENT_COLOR : 0xFF374151);
            UIUtils.drawPixelText(context, this.textRenderer, "Back", backX + 12, backY + 6, UIUtils.TEXT_COLOR);
        } else {
            visualsPanel.render(context, this.textRenderer, mx, my);
            hotKeysPanel.render(context, this.textRenderer, mx, my);
        }
        super.render(context, mx, my, delta);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        if (settingsPanel != null) {
            // Клік по BACK
            if (mx >= settingsPanel.x + settingsPanel.width - 70 && mx <= settingsPanel.x + settingsPanel.width - 20 && my >= settingsPanel.y + 15 && my <= settingsPanel.y + 35) {
                settingsPanel = null; currentSettingsModule = null; return true;
            }
            // Клік по ON/OFF (mainToggle)
            if (mx >= settingsPanel.mainToggle.x && mx <= settingsPanel.mainToggle.x + settingsPanel.mainToggle.width && my >= settingsPanel.mainToggle.y && my <= settingsPanel.mainToggle.y + settingsPanel.mainToggle.height) {
                currentSettingsModule.toggle(); return true;
            }
            if (!(mx >= settingsPanel.x && mx <= settingsPanel.x + settingsPanel.width && my >= settingsPanel.y && my <= settingsPanel.y + settingsPanel.height)) {
                settingsPanel = null; currentSettingsModule = null;
            }
        } else {
            ModuleComponent clicked = visualsPanel.mouseClicked(mx, my, button);
            if (clicked != null) {
                currentSettingsModule = clicked.module;
                settingsPanel = new Panel((width - 400) / 2, (height - 250) / 2, 400, 250, currentSettingsModule.name + " Settings", true);
                // Ставимо кнопку вмикання видною у верхньому лівому куті панелі налаштувань
                settingsPanel.mainToggle.x = settingsPanel.x + 25;
                settingsPanel.mainToggle.y = settingsPanel.y + 40;
            }
        }
        return super.mouseClicked(mx, my, button);
    }
}