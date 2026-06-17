package com.lyats.lyatsclient.module.impl;

import com.lyats.lyatsclient.module.Module;
import net.minecraft.client.MinecraftClient;

public class FastRender extends Module {
    public FastRender() { super("FastRender"); }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || !toggled) return;
        
        // Виведемо в консоль (лог) справжній тип твоїх частинок
        Object particles = mc.options.getParticles().getValue();
        System.out.println("DEBUG: Твій клас частинок: " + particles.getClass().getName());
        
        // Вимкнемо, щоб не засмічувати консоль
        this.toggle(); 
    }
}