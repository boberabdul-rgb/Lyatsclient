package com.lyats.lyatsclient.module.impl;

import com.lyats.lyatsclient.module.Module;
import com.lyats.lyatsclient.ui.UIUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import java.util.ArrayList;
import java.util.List;

public class Keystrokes extends Module {

    private List<Long> leftClicks = new ArrayList<>();
    private List<Long> rightClicks = new ArrayList<>();
    private boolean leftWasPressed = false;
    private boolean rightWasPressed = false;

    public Keystrokes() {
        super("Keystrokes");
    }

    @Override
    public void onRender(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options == null) return;

        // Логіка підрахунку CPS
        boolean lPressed = client.options.attackKey.isPressed();
        boolean rPressed = client.options.useKey.isPressed();
        
        if (lPressed && !leftWasPressed) leftClicks.add(System.currentTimeMillis());
        if (rPressed && !rightWasPressed) rightClicks.add(System.currentTimeMillis());
        
        leftWasPressed = lPressed;
        rightWasPressed = rPressed;

        long time = System.currentTimeMillis();
        // Видаляємо кліки, старіші за 1 секунду (1000 мс)
        leftClicks.removeIf(t -> time - t > 1000);
        rightClicks.removeIf(t -> time - t > 1000);

        int startX = 10;
        int startY = 50;
        int size = 26;
        int gap = 2;

        // W, A, S, D
        drawKey(context, client, startX + size + gap, startY, size, client.options.forwardKey.isPressed(), "W");
        drawKey(context, client, startX, startY + size + gap, size, client.options.leftKey.isPressed(), "A");
        drawKey(context, client, startX + size + gap, startY + size + gap, size, client.options.backKey.isPressed(), "S");
        drawKey(context, client, startX + (size + gap) * 2, startY + size + gap, size, client.options.rightKey.isPressed(), "D");

        // Мишка (LMB / RMB) + CPS
        int mouseWidth = (size * 3 + gap * 2) / 2 - gap / 2;
        drawKey(context, client, startX, startY + (size + gap) * 2, mouseWidth, lPressed, "LMB " + leftClicks.size() + " CPS");
        drawKey(context, client, startX + mouseWidth + gap, startY + (size + gap) * 2, mouseWidth, rPressed, "RMB " + rightClicks.size() + " CPS");

        // ПРОБІЛ (Space)
        int spaceWidth = size * 3 + gap * 2;
        drawKey(context, client, startX, startY + (size + gap) * 3, spaceWidth, client.options.jumpKey.isPressed(), "SPACE");
    }

    private void drawKey(DrawContext context, MinecraftClient client, int x, int y, int width, boolean pressed, String name) {
        int bgColor = pressed ? UIUtils.ACCENT_COLOR : 0x881E1E2F;
        int textColor = pressed ? 0xFFFFFFFF : UIUtils.TEXT_COLOR;

        UIUtils.drawRoundedRect(context, x, y, width, 26, 6, bgColor);
        
        int textWidth = client.textRenderer.getWidth(name);
        UIUtils.drawPixelText(context, client.textRenderer, name, x + (width / 2) - (textWidth / 2), y + 9, textColor);
    }
}