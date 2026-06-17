package com.lyats.lyatsclient.module.impl;

import com.lyats.lyatsclient.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;

public class Glow extends Module {

    public Glow() {
        super("Glow");
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null && client.player != null) {
            // Проходимось по всіх сутностях у світі
            for (Entity entity : client.world.getEntities()) {
                // Робимо так, щоб світилися всі, КРІМ нас самих
                if (entity != client.player) {
                    entity.setGlowing(true);
                }
            }
        }
    }

    @Override
    public void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null) {
            // Вимикаємо світіння всім сутностям при деактивації модуля
            for (Entity entity : client.world.getEntities()) {
                entity.setGlowing(false);
            }
        }
    }
}