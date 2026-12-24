package de.Roboter007.moderntabs.util;

import de.Roboter007.moderntabs.tab.extensions.SpriteContentsExtension;
import de.Roboter007.moderntabs.tab.extensions.TickerExtension;
import de.Roboter007.moderntabs.tab.section.states.AnimationMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;

public class AnimationUtil {

    public static void handleAnimatableSprites(ResourceLocation spriteLocation, AnimationMode animationMode, boolean isHovering) {
        if (animationMode == AnimationMode.PLAY_ON_HOVER) {
            setPlaying(spriteLocation, isHovering);
        } else if (animationMode == AnimationMode.PLAY_CONTINUOUSLY) {
            setPlaying(spriteLocation, true);
        } else if (animationMode == AnimationMode.NOT_ANIMATED) {
            setPlaying(spriteLocation, false);
        }
    }

    public static void setPlaying(ResourceLocation spriteLocation, boolean playing) {
        TextureAtlasSprite sprite = Minecraft.getInstance().getGuiSprites().getSprite(spriteLocation);
        SpriteContents.Ticker ticker = ((SpriteContentsExtension) sprite.contents()).moderntabs$getTicker();

        if (ticker instanceof TickerExtension extension) {
            extension.moderntabs$setPlaying(playing);
        }
    }
}
