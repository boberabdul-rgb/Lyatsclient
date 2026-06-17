package com.lyats.lyatsclient.components;

import com.lyats.lyatsclient.ui.UIUtils;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public class HotKeyComponent {
    public String name;
    public String key;
    public int x, y;

    public HotKeyComponent(String name, String key, int x, int y) {
        this.name = name;
        this.key = key;
        this.x = x;
        this.y = y;
    }

    public void render(DrawContext context, TextRenderer tr) {
        String hotKeyText = name + " (" + key + ")";
        UIUtils.drawPixelText(context, tr, hotKeyText, x, y, UIUtils.TEXT_COLOR);
    }
}