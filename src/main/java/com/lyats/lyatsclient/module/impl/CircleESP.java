package com.lyats.lyatsclient.module.impl;

import com.lyats.lyatsclient.module.Module;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class CircleESP extends Module {

    public CircleESP() {
        super("Circle ESP");
    }

    // Універсальний метод: сам знаходить правильну назву шейдера у твоїй версії гри
    private void bindPositionColorShader() {
        try {
            for (java.lang.reflect.Method m : GameRenderer.class.getDeclaredMethods()) {
                if (m.getName().toLowerCase().contains("positioncolor") && m.getParameterCount() == 0) {
                    Object supplier = m.invoke(null);
                    for (java.lang.reflect.Method setShader : RenderSystem.class.getDeclaredMethods()) {
                        if (setShader.getName().equals("setShader") && setShader.getParameterCount() == 1) {
                            setShader.invoke(null, supplier);
                            return;
                        }
                    }
                }
            }
        } catch (Exception ignored) {}
    }

    @Override
    public void onWorldRender(MatrixStack matrices, float tickDelta, Camera camera) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null) return;

        Vec3d camPos = camera.getPos();

        // Налаштовуємо OpenGL для преміум-ефектів (видимість крізь стіни)
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest(); 
        RenderSystem.disableCull(); 
        RenderSystem.lineWidth(3.0f); // Товщина нашого кола
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        // Підключаємо "фарбу" через наш хак
        bindPositionColorShader();

        Tessellator tessellator = Tessellator.getInstance();

        for (Entity entity : client.world.getEntities()) {
            if (entity == client.player) continue; // Себе ігноруємо
            
            if (entity instanceof LivingEntity) {
                // Інтерполяція (lerp) для плавності
                double x = MathHelper.lerp(tickDelta, entity.lastRenderX, entity.getX()) - camPos.x;
                double y = MathHelper.lerp(tickDelta, entity.lastRenderY, entity.getY()) - camPos.y;
                double z = MathHelper.lerp(tickDelta, entity.lastRenderZ, entity.getZ()) - camPos.z;

                matrices.push();
                matrices.translate(x, y + 0.05, z); // Піднімаємо на 5 см
                
                // Анімація "дихання"
                float floatAnim = (float) Math.sin((System.currentTimeMillis() % 2000L) / 2000.0f * Math.PI * 2) * 0.1f;
                matrices.translate(0, floatAnim, 0);

                Matrix4f matrix = matrices.peek().getPositionMatrix();
                BufferBuilder buffer = tessellator.begin(VertexFormat.DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

                int segments = 60; // Висока якість круга
                float radius = entity.getWidth() * 1.3f; 
                float timeOffset = (System.currentTimeMillis() % 3000L) / 3000.0f * (float) (Math.PI * 2);

                for (int i = 0; i <= segments; i++) {
                    double rad = Math.toRadians((i * 360.0) / segments) + timeOffset;
                    float px = (float) (Math.cos(rad) * radius);
                    float pz = (float) (Math.sin(rad) * radius);
                    
                    // Градієнт прозорості (переливання хвоста)
                    int alpha = (int) (150 + 105 * Math.sin(rad * 3 + timeOffset * 2)); 
                    if (alpha > 255) alpha = 255;
                    if (alpha < 30) alpha = 30;

                    // Заливаємо фіолетовий колір
                    buffer.vertex(matrix, px, 0, pz).color(139, 92, 246, alpha);
                }

                BufferRenderer.drawWithGlobalProgram(buffer.end());
                matrices.pop();
            }
        }

        // Повертаємо дефолтні налаштування гри
        RenderSystem.lineWidth(1.0f);
        RenderSystem.enableCull();
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
    }
}