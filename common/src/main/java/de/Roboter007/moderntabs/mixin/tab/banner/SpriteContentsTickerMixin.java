package de.Roboter007.moderntabs.mixin.tab.banner;

import de.Roboter007.moderntabs.tab.extensions.TickerExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.client.renderer.texture.SpriteContents$Ticker")
public class SpriteContentsTickerMixin implements TickerExtension {

    @Unique
    private boolean moderntabs$playing = true;

    @Inject(method = "tickAndUpload", at = @At("HEAD"), cancellable = true)
    private void moderntabs$skipTickWhenPaused(int x, int y, CallbackInfo ci) {
        if (!this.moderntabs$playing) {
            ci.cancel();
        }
    }

    @Override
    public void moderntabs$setPlaying(final boolean playing) {
        this.moderntabs$playing = playing;
    }

    @Override
    public boolean moderntabs$isPlaying() {
        return this.moderntabs$playing;
    }
}
