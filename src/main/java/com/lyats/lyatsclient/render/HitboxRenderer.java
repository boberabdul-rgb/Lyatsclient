package com.lyats.lyatsclient.render;

import com.lyats.lyatsclient.module.ModuleManager;
import com.lyats.lyatsclient.module.impl.Hitboxes;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;

public class HitboxRenderer {
    public static void render(WorldRenderContext context) {
        Hitboxes hb = ModuleManager.getModule(Hitboxes.class);
        
        if (hb == null || !hb.toggled) return;
        
        // Твій код рендеру боксів
        float r = hb.r;
        float g = hb.g;
        float b = hb.b;
    }
}