package de.Roboter007.moderntabs.mixin.tab.scrollbar;

import com.llamalad7.mixinextras.sugar.Local;
import de.Roboter007.moderntabs.graphics.CustomGuiGraphics;
import de.Roboter007.moderntabs.tab.extensions.CreativeModeTabExtension;
import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.tab.scrollbar.Scrollbar;
import de.Roboter007.moderntabs.util.AnimationUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(CreativeModeInventoryScreen.class)
public class CreativeModeInventoryMixin {

    @Shadow
    private static CreativeModeTab selectedTab;

    @Redirect(method = "renderBg", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lnet/minecraft/resources/ResourceLocation;IIII)V"))
    public void renderScroller(GuiGraphics guiGraphics, ResourceLocation sprite, int x, int y, int width, int height, @Local(name = "mouseX") int mouseX, @Local(name = "mouseY") int mouseY) {
        CreativeModeTabExtension tabExtension = (CreativeModeTabExtension) selectedTab;

        if(tabExtension.moderntabs$hasCustomScrollbar()) {
            Scrollbar scrollbar = tabExtension.moderntabs$getScrollbar();
            ResourceLocation customSpriteLocation = scrollbar.getSpriteLocation();
            SimpleColor color = tabExtension.moderntabs$getColor();

            ResourceLocation spriteLocation = customSpriteLocation != null ? customSpriteLocation : sprite;
            SimpleColor scrollbarColor = scrollbar.getColor();
            if(scrollbarColor != null) {
                color = scrollbarColor;
            }

            x = x + scrollbar.getOffset().x();
            y = y + scrollbar.getOffset().y();

            boolean isHovering = mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
            AnimationUtil.handleAnimatableSprites(spriteLocation, scrollbar.getAnimationMode(), isHovering);

            // set color
            if (color != null) {
                guiGraphics.setColor(color.normalizedRed(), color.normalizedGreen(), color.normalizedBlue(), color.normalizedAlpha());
            }

            // render
            if (tabExtension.moderntabs$hasCustomScrollbar()) {
                CustomGuiGraphics customGuiGraphics = (CustomGuiGraphics) guiGraphics;
                customGuiGraphics.moderntabs$blitSprite(spriteLocation, sprite, x, y, width, height);
            } else {
                guiGraphics.blitSprite(sprite, x, y, width, height);
            }

            // reset color
            if (color != null) {
                guiGraphics.setColor(1.0f, 1.0f, 1.0f, 1.0f);
            }
        } else {
            guiGraphics.blitSprite(sprite, x, y, width, height);
        }
    }
}
