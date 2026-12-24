package de.Roboter007.moderntabs.tab.section.toggle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.tab.section.states.ElementOrientation;
import de.Roboter007.moderntabs.tab.section.states.ToggleState;
import net.minecraft.util.StringRepresentable;

import java.util.Optional;

import static de.Roboter007.moderntabs.util.CodecUtil.nullable;

public class SectionToggle {

    public static final Codec<SectionToggle> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            StringRepresentable.fromEnum(ToggleState::values).fieldOf("defaultState").forGetter(SectionToggle::getDefaultState),
            StringRepresentable.fromEnum(ElementOrientation::values).fieldOf("orientation").forGetter(SectionToggle::getOrientation),
            SimpleColor.CODEC.optionalFieldOf("color").forGetter(nullable(SectionToggle::getColor))
        ).apply(instance, SectionToggle::codec));

    private ToggleState defaultState = ToggleState.EXPANDED;
    private ElementOrientation orientation = ElementOrientation.RIGHT;
    private SimpleColor color = null;

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    private static SectionToggle codec(ToggleState defaultState, ElementOrientation orientation, Optional<SimpleColor> color) {
        return new SectionToggle(defaultState, orientation, color.orElse(null));
    }

    public SectionToggle(ToggleState defaultState, ElementOrientation orientation, SimpleColor color) {
        this.defaultState = defaultState;
        this.orientation = orientation;
        this.color = color;
    }

    public SectionToggle() {}

    public SectionToggle defaultState(ToggleState defaultState) {
        this.defaultState = defaultState;
        return this;
    }

    public SectionToggle orientation(ElementOrientation orientation) {
        this.orientation = orientation;
        return this;
    }

    public SectionToggle color(SimpleColor color) {
        this.color = color;
        return this;
    }

    public ToggleState getDefaultState() {
        return defaultState;
    }

    public ElementOrientation getOrientation() {
        return orientation;
    }

    public SimpleColor getColor() {
        return color;
    }
}
