package com.lyats.lyatsclient.module;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.Camera;

public abstract class Module {
    public String name;
    public boolean toggled;

    public Module(String name) {
        this.name = name;
    }

    public void toggle() {
        this.toggled = !this.toggled;
        if (this.toggled) onEnable();
        else onDisable();
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}
    public void onRender(DrawContext context) {} 
    public void onWorldRender(MatrixStack matrices, float tickDelta, Camera camera) {}
}