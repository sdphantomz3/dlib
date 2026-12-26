package com.drypted.dlib.client.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class RenderUtil {

    public static void push(GuiGraphicsExtractor g) {
        //? if >=1.21.6 {
        g.pose().pushMatrix();
        //?} else {
        /*g.pose().pushPose();
        *///?}
    }

    public static void pop(GuiGraphicsExtractor g) {
        //? if >=1.21.6 {
        g.pose().popMatrix();
        //?} else {
        /*g.pose().popPose();
        *///?}
    }

    public static void translate(GuiGraphicsExtractor g, float x, float y) {
        //? if >=1.21.6 {
        g.pose().translate(x, y);
        //?} else {
        /*g.pose().translate(x, y, 0.0f);
        *///?}
    }

    public static void scale(GuiGraphicsExtractor g, float x, float y) {
        //? if >=1.21.6 {
        g.pose().scale(x, y);
        //?} else {
        /*g.pose().scale(x, y, 1.0f);
        *///?}
    }

    public static void drawText(GuiGraphicsExtractor g, String text, int x, int y, int color, boolean shadow) {
        Font font = Minecraft.getInstance().font;
        //? if >=26.1 {
        g.text(font, text, x, y, color, shadow);
        //?} else {
        /*g.drawString(font, text, x, y, color, shadow);
        *///?}
    }

    public static void drawItem(GuiGraphicsExtractor g, ItemStack stack, int x, int y) {
        //? if >=26.1 {
        g.fakeItem(stack, x, y);
        //?} else {
        /*g.renderItem(stack, x, y);
        *///?}
    }

    public static void drawTooltip(GuiGraphicsExtractor g, Component tooltip, int x, int y) {
        //? if >=1.21.6 {
        g.setTooltipForNextFrame(tooltip, x, y);
        //?} else {
        /*g.renderTooltip(Minecraft.getInstance().font, tooltip, x, y);
        *///?}
    }

    public static void drawItemDecorations(GuiGraphicsExtractor g, ItemStack stack, int x, int y) {
        //? if >=26.1 {
        g.itemDecorations(Minecraft.getInstance().font, stack, x, y, null);
        //?} else {
        /*g.renderItemDecorations(Minecraft.getInstance().font, stack, x, y);
        *///?}
    }

    /**
     * Draws text that scales accurately and calculates precise alpha shifts.
     */
    public static void drawScaledText(GuiGraphicsExtractor g, String text, float scale, int x, int y, int colorInt, float alpha, boolean drawShadow) {
        int r = (colorInt >> 16) & 0xFF;
        int gChan = (colorInt >> 8) & 0xFF;
        int b = colorInt & 0xFF;
        int a = (int) (((colorInt >> 24) & 0xFF) * alpha);

        // Default to maximum alpha base if none is embedded inside the hex color
        if (((colorInt >> 24) & 0xFF) == 0) {
            a = (int) (255 * alpha);
        }

        int finalColor = (a << 24) | (r << 16) | (gChan << 8) | b;

        push(g);
        translate(g, x, y);
        scale(g, scale, scale);
        drawText(g, text, 0, 0, finalColor, drawShadow);
        pop(g);
    }

    /**
     * Draws an item icon using the item model rendering.
     */
    public static void drawItemIcon(GuiGraphicsExtractor g, ItemStack stack, int x, int y, int width, int height) {
        if (stack == null || stack.isEmpty()) return;
        try {
            drawItem(g, stack, x, y);
            drawItemDecorations(g, stack, x, y);
        } catch (Exception ignored) {
            // Draw a fallback purple placeholder
            g.fill(x, y, x + width, y + height, 0xFF8844AA);
        }
    }
}
