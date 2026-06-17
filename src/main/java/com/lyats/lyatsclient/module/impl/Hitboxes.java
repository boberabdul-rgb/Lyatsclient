package com.lyats.lyatsclient.module.impl;

import com.lyats.lyatsclient.module.Module;
import net.minecraft.client.MinecraftClient;

public class Hitboxes extends Module {
    
    // Змінні кольору (RGB), які шукає твій HitboxRenderer
    // За замовчуванням поставимо білий колір (1.0, 1.0, 1.0)
    public float r = 1.0f;
    public float g = 1.0f;
    public float b = 1.0f;

    public Hitboxes() {
        super("Hitboxes");
    }

    @Override
    public void onEnable() {
        // Вмикаємо ванільні хітбокси
        MinecraftClient.getInstance().getEntityRenderDispatcher().setRenderHitboxes(true);
    }

    @Override
    public void onDisable() {
        // Вимикаємо
        MinecraftClient.getInstance().getEntityRenderDispatcher().setRenderHitboxes(false);
    }
}