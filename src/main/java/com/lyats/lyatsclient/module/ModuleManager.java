package com.lyats.lyatsclient.module;

import com.lyats.lyatsclient.module.impl.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.Camera;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final List<Module> modules = new ArrayList<>();

    public static void init() {
        modules.add(new AutoSprint());
        modules.add(new Keystrokes());
        modules.add(new FullBright());
        modules.add(new Hitboxes());
        modules.add(new Glow());
        modules.add(new ClickGUI());
        // ДОДАЄМО НАШ НОВИЙ 3D ВІЗУАЛ
        modules.add(new CircleESP()); 
    }

    public static void onTick() {
        for (Module m : modules) {
            if (m.toggled) m.onTick();
        }
    }

    public static void onRender(DrawContext context) {
        for (Module m : modules) {
            if (m.toggled) m.onRender(context);
        }
    }

    // ВИКЛИКАЄМО 3D РЕНДЕР ДЛЯ УВІМКНЕНИХ МОДУЛІВ
    public static void onWorldRender(MatrixStack matrices, float tickDelta, Camera camera) {
        for (Module m : modules) {
            if (m.toggled) m.onWorldRender(matrices, tickDelta, camera);
        }
    }

    public static <T extends Module> T getModule(Class<T> clazz) {
        return (T) modules.stream().filter(m -> m.getClass() == clazz).findFirst().orElse(null);
    }
}