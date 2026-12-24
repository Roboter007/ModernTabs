package de.Roboter007.moderntabs.tab.background;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.tab.AnimatableTabElement;
import de.Roboter007.moderntabs.tab.section.decoration.Banner;
import de.Roboter007.moderntabs.tab.section.states.AnimationMode;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;

import java.util.Optional;

import static de.Roboter007.moderntabs.util.CodecUtil.nullable;

public class TabBackground {

    public static final Codec<TabBackground> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            SimpleColor.CODEC.optionalFieldOf("color").forGetter(nullable(TabBackground::getColor)),
            ResourceLocation.CODEC.optionalFieldOf("backgroundLocation").forGetter(nullable(TabBackground::getBackgroundLocation)),
            StringRepresentable.fromEnum(AnimationMode::values).optionalFieldOf("animation_mode", AnimationMode.NOT_ANIMATED).forGetter(TabBackground::getAnimationMode)
    ).apply(instance, TabBackground::codec));

    private SimpleColor color = null;
    private ResourceLocation backgroundLocation = null;
    private AnimationMode animationMode = AnimationMode.NOT_ANIMATED;

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    private static TabBackground codec(Optional<SimpleColor> color, Optional<ResourceLocation> backgroundLocation, AnimationMode animationMode) {
        return new TabBackground(color.orElse(null), backgroundLocation.orElse(null), animationMode);
    }

    public TabBackground(SimpleColor color, ResourceLocation backgroundLocation, AnimationMode animationMode) {
        this.color = color;
        this.backgroundLocation = backgroundLocation;
        this.animationMode = animationMode;
    }

    public TabBackground() {}

    public TabBackground color(SimpleColor color) {
        this.color = color;
        return this;
    }

    public TabBackground backgroundLocation(ResourceLocation backgroundLocation) {
        this.backgroundLocation = backgroundLocation;
        return this;
    }

    public TabBackground animationMode(AnimationMode animationMode) {
        this.animationMode = animationMode;
        return this;
    }

    public boolean hasCustomColor() {
        return this.color != null;
    }

    public boolean hasCustomBackgroundLocation() {
        return this.backgroundLocation != null;
    }

    public SimpleColor getColor() {
        return color;
    }

    public ResourceLocation getBackgroundLocation() {
        return backgroundLocation;
    }

    public AnimationMode getAnimationMode() {
        return animationMode;
    }
}
