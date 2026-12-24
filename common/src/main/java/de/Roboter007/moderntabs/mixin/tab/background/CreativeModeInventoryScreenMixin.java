package de.Roboter007.moderntabs.mixin.tab.background;

import com.llamalad7.mixinextras.sugar.Local;
import de.Roboter007.moderntabs.ModernTabs;
import de.Roboter007.moderntabs.tab.background.TabBackground;
import de.Roboter007.moderntabs.tab.extensions.CreativeModeTabExtension;
import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.util.AnimationUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Objects;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeModeInventoryScreenMixin extends EffectRenderingInventoryScreen<CreativeModeInventoryScreen.ItemPickerMenu> {

    @Shadow
    private static CreativeModeTab selectedTab;

    public CreativeModeInventoryScreenMixin(CreativeModeInventoryScreen.ItemPickerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Redirect(method = "renderBg", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Lnet/minecraft/resources/ResourceLocation;IIIIII)V"))
    protected void renderBg(GuiGraphics guiGraphics, ResourceLocation atlasLocation, int x, int y, int uOffset, int vOffset, int uWidth, int vHeight, @Local(name = "mouseX") int mouseX, @Local(name = "mouseY") int mouseY) {
        CreativeModeTabExtension extension = (CreativeModeTabExtension) selectedTab;

        SimpleColor color = extension.moderntabs$getColor();

        if(color != null) {
            // set color
            guiGraphics.setColor(color.normalizedRed(), color.normalizedGreen(), color.normalizedBlue(), color.normalizedAlpha());
        }

        if(extension.moderntabs$hasCustomBackground()) {
            TabBackground tabBackground = extension.moderntabs$getBackground();
            ResourceLocation backgroundLocation = tabBackground.getBackgroundLocation();

            SimpleColor backgroundColor = tabBackground.getColor();
            if(backgroundColor != null) {
                color = backgroundColor;
            }

            if(backgroundLocation != null) {
                boolean isHovering = mouseX >= x && mouseX <= x + this.imageWidth && mouseY >= y && mouseY <= y + this.imageWidth;
                AnimationUtil.handleAnimatableSprites(backgroundLocation, tabBackground.getAnimationMode(), isHovering);

                // render custom background sprites
                guiGraphics.blitSprite(backgroundLocation, this.imageWidth, this.imageHeight, uOffset, vOffset, x, y, uWidth, vHeight);
            } else {
                // render default background
                guiGraphics.blit(atlasLocation, x, y, uOffset, vOffset, uWidth, vHeight);
            }
        } else {
            guiGraphics.blit(atlasLocation, x, y, uOffset, vOffset, uWidth, vHeight);
        }


        if(color != null) {
            // reset color
            guiGraphics.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
}
