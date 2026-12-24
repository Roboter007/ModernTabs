package de.Roboter007.moderntabs.tab;

import de.Roboter007.moderntabs.tab.section.states.AnimationMode;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector2i;

public abstract class AnimatableTabElement<T extends AnimatableTabElement<?>> extends TabElement<T> {

    protected ResourceLocation spriteLocation;
    protected AnimationMode animationMode;

    public AnimatableTabElement(Vector2i offset, ResourceLocation spriteLocation, AnimationMode animationMode) {
        super(offset);
        this.spriteLocation = spriteLocation;
        this.animationMode = animationMode;
    }

    public T animationMode(AnimationMode animationMode) {
        this.animationMode = animationMode;
        return this.self();
    }

    public T spriteLocation(ResourceLocation spriteLocation) {
        this.spriteLocation = spriteLocation;
        return this.self();
    }

    public AnimationMode getAnimationMode() {
        return animationMode;
    }

    public ResourceLocation getSpriteLocation() {
        return spriteLocation;
    }

    @SuppressWarnings("unchecked")
    protected T self() {
        return (T) this;
    }
}
