package de.Roboter007.moderntabs.tab.scrollbar;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.tab.AnimatableTabElement;
import de.Roboter007.moderntabs.tab.section.states.AnimationMode;
import de.Roboter007.moderntabs.util.CodecUtil;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import org.joml.Vector2i;

import java.util.Optional;

import static de.Roboter007.moderntabs.util.CodecUtil.nullable;

//ToDo: implement & replace the ResourceLocation in TabDesign with it
public class Scrollbar extends AnimatableTabElement<Scrollbar> {

    private SimpleColor color;

    public static final Codec<Scrollbar> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            CodecUtil.VECTOR2I_CODEC.optionalFieldOf("offset", new Vector2i()).forGetter(Scrollbar::getOffset),
            ResourceLocation.CODEC.optionalFieldOf("spriteLocation").forGetter(nullable(Scrollbar::getSpriteLocation)),
            SimpleColor.CODEC.optionalFieldOf("color").forGetter(nullable(Scrollbar::getColor)),
            StringRepresentable.fromEnum(AnimationMode::values).optionalFieldOf("animation_mode", AnimationMode.NOT_ANIMATED).forGetter(Scrollbar::getAnimationMode)
    ).apply(instance, Scrollbar::codec));

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    private static Scrollbar codec(Vector2i offset, Optional<ResourceLocation> spriteLocation, Optional<SimpleColor> color, AnimationMode animationMode) {
        return new Scrollbar(offset, spriteLocation.orElse(null), color.orElse(null), animationMode);
    }

    public Scrollbar(Vector2i offset, ResourceLocation spriteLocation, SimpleColor color, AnimationMode animationMode) {
        super(offset, spriteLocation, animationMode);
        this.color = color;
    }

    public Scrollbar() {
        super(new Vector2i(), null, AnimationMode.NOT_ANIMATED);
    }

    public Scrollbar color(SimpleColor color) {
        this.color = color;
        return this;
    }

    public SimpleColor getColor() {
        return color;
    }
}
