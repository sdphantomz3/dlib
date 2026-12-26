package com.drypted.dlib.client.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ImageButton;
//? if >=1.20.2 {
import net.minecraft.client.gui.components.WidgetSprites;
//?}
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.drypted.dlib.DLib;
import com.drypted.dlib.client.gui.DLibMainScreen;
import com.drypted.dlib.client.util.ClientCompat;
import com.drypted.dlib.client.util.RenderUtil;

@Mixin(PauseScreen.class)
public class PauseScreenMixin extends Screen {

    protected PauseScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("RETURN"))
    private void DLib$addConfigButton(CallbackInfo ci) {
        if (this.minecraft == null || this.minecraft.player == null) return;

        int iconSize = 20;
        int gap = 4;
        int margin = 10;

        String labelText = "Drypted Mod's Config";
        float scale = 1.0f;              // adjust as needed
        int color = 0xFFFFFF;            // white
        float alpha = 1.0f;
        boolean shadow = true;

        // Measure text (unscaled)
        int textWidth = this.minecraft.font.width(labelText);
        int totalWidth = iconSize + gap + (int)(textWidth * scale);

        // Bottom left
        int iconX = margin;
        int iconY = this.height - iconSize - margin;

        // Vertically centre text with the icon
        int textX = iconX + iconSize + gap;
        int textY = iconY + (int)((iconSize - this.minecraft.font.lineHeight * scale) / 2);

        //? if >=1.20.2 {
        WidgetSprites gearSprites = new WidgetSprites(
            ClientCompat.id(DLib.MOD_ID, "config"),
            ClientCompat.id(DLib.MOD_ID, "config-highlighted")
        );
        ImageButton configButton = new ImageButton(
            iconX, iconY,
            iconSize, iconSize,
            gearSprites,
            button -> ClientCompat.setScreen(new DLibMainScreen(this))
        );
        //?} else {
        /*Identifier configTexture = ClientCompat.id(DLib.MOD_ID, "textures/gui/sprites/config.png");
        ImageButton configButton = new ImageButton(
            iconX, iconY,
            iconSize, iconSize,
            0, 0, 0,
            configTexture, 20, 20,
            button -> ClientCompat.setScreen(new DLibMainScreen(this))
        );
        *///?}

        // Add the button as a widget
        this.addRenderableWidget(configButton);

        // Add the label as a lightweight widget
        this.addRenderableWidget(new LabelWidget(textX, textY, textWidth, labelText, scale, color, alpha, shadow));
    }

    private static final class LabelWidget extends AbstractWidget {
        private final String text;
        private final float scale;
        private final int color;
        private final float alpha;
        private final boolean shadow;

        private LabelWidget(int x, int y, int width, String text, float scale, int color, float alpha, boolean shadow) {
            super(x, y, Math.max(1, width), 9, Component.empty());
            this.text = text;
            this.scale = scale;
            this.color = color;
            this.alpha = alpha;
            this.shadow = shadow;
            this.active = false;
        }

        @Override
        //? if >=26.4 {
        public void extractWidgetRenderState(GuiGraphicsExtractor graphics) {
        //?} else if >=26.1 {
        /*public void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        *///?} else {
        /*public void renderWidget(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        *///?}
            RenderUtil.drawScaledText(graphics, text, scale, getX(), getY(), color, alpha, shadow);
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        }
    }
}
