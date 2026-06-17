package com.lyats.lyatsclient;

import com.lyats.lyatsclient.module.ModuleManager;
import com.lyats.lyatsclient.module.impl.Keystrokes;
import com.lyats.lyatsclient.module.impl.CrosshairIndicator;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class HudRenderer {
    public static void render(DrawContext context, RenderTickCounter tickDelta) {
        Keystrokes ks = ModuleManager.getModule(Keystrokes.class);
        CrosshairIndicator ci = ModuleManager.getModule(CrosshairIndicator.class);

        if (ks != null && ks.toggled) {
            // Твій код рендеру клавіш
        }
        
        if (ci != null && ci.toggled) {
            // Твій код рендеру прицілу
        }
    }
}