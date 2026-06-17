package com.lyats.lyatsclient;

import com.lyats.lyatsclient.VisualClientScreen;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import com.lyats.lyatsclient.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LyatsClient implements ClientModInitializer {
    
    public static final Logger LOGGER = LoggerFactory.getLogger("NanoBanana");
    private static KeyBinding guiKeyBinding;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();

        guiKeyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Open ClickGUI",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, 
                "NanoBanana Client"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (guiKeyBinding.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new NanoBananaScreen());
                }
            }
        });

        // ОСЬ ВОНО! Підключаємо наш 3D-рендер назад до світу!
        // Передаємо 1.0F, щоб компілятор не сварився на різні версії Fabric
        WorldRenderEvents.LAST.register(context -> {
            ModuleManager.onWorldRender(context.matrixStack(), 1.0F, context.camera());
        });

        LOGGER.info("NanoBanana Client Initialized successfully!");
    }
}