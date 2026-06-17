package com.lyats.lyatsclient.module.impl;

import com.lyats.lyatsclient.module.Module;
import net.minecraft.client.MinecraftClient;

public class FullBright extends Module {
    private double oldGamma = 1.0; // Запам'ятовуємо стару яскравість

    public FullBright() {
        super("Full Bright");
    }

    @Override
    public void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options != null) {
            // Зберігаємо поточну яскравість і викручуємо на 100
            oldGamma = client.options.getGamma().getValue();
            client.options.getGamma().setValue(100.0); 
        }
    }

    @Override
    public void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options != null) {
            // Повертаємо стандартну яскравість
            client.options.getGamma().setValue(oldGamma); 
        }
    }
}