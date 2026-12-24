package de.Roboter007.moderntabs.tab.searchbar;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.ModernTabs;
import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.tab.AnimatableTabElement;
import de.Roboter007.moderntabs.tab.TabElement;
import de.Roboter007.moderntabs.tab.button.TabButton;
import de.Roboter007.moderntabs.tab.section.states.AnimationMode;
import de.Roboter007.moderntabs.tab.section.states.ElementOrientation;
import de.Roboter007.moderntabs.util.CodecUtil;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2i;

import java.util.Objects;
import java.util.Optional;

import static de.Roboter007.moderntabs.util.CodecUtil.nullable;

public class Searchbar extends AnimatableTabElement<Searchbar> {
    public static final ResourceLocation DEFAULT_SEARCHBAR_LOCATION = ModernTabs.path("searchbar/default_searchbar");

    public static final Codec<Searchbar> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            CodecUtil.VECTOR2I_CODEC.optionalFieldOf("offset", new Vector2i()).forGetter(Searchbar::getOffset),
            ResourceLocation.CODEC.optionalFieldOf("spriteLocation", DEFAULT_SEARCHBAR_LOCATION).forGetter(Searchbar::getSpriteLocation),
            SimpleColor.CODEC.optionalFieldOf("color").forGetter(nullable(Searchbar::getColor)),
            StringRepresentable.fromEnum(AnimationMode::values).optionalFieldOf("animation_mode", AnimationMode.NOT_ANIMATED).forGetter(Searchbar::getAnimationMode),
            ResourceLocation.CODEC.optionalFieldOf("fontLocation").forGetter(nullable(Searchbar::getFontLocation)),
            StringRepresentable.fromEnum(ElementOrientation::values).optionalFieldOf("orientation", ElementOrientation.RIGHT).forGetter(Searchbar::getOrientation),
            Codec.INT.optionalFieldOf("width", 90).forGetter(Searchbar::getWidth),
            Codec.INT.optionalFieldOf("height", 12).forGetter(Searchbar::getHeight),
            Codec.INT.optionalFieldOf("editBoxWidth", 89).forGetter(Searchbar::getEditBoxWidth),
            Codec.INT.optionalFieldOf("editBoxHeight", 9).forGetter(Searchbar::getEditBoxHeight)
    ).apply(instance, Searchbar::codec));

    @Nullable
    private SimpleColor color = null;
    private ResourceLocation fontLocation = null;
    private ElementOrientation orientation = ElementOrientation.RIGHT;

    private int width = 90;
    private int height = 12;
    private int editBoxWidth = 89;
    private int editBoxHeight = 9;

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    private static Searchbar codec(Vector2i offset, ResourceLocation searchbarLocation, Optional<SimpleColor> color, AnimationMode animationMode, Optional<ResourceLocation> fontLocation, ElementOrientation orientation, Integer width, Integer height, Integer editBoxWidth, Integer editBoxHeight) {
        return new Searchbar(offset, searchbarLocation, color.orElse(null), animationMode, fontLocation.orElse(null), orientation, width, height, editBoxWidth, editBoxHeight);
    }

    public Searchbar(Vector2i offset, @NotNull ResourceLocation spriteLocation, @Nullable SimpleColor color, AnimationMode animationMode, @Nullable ResourceLocation fontLocation, ElementOrientation orientation, int width, int height, int editBoxWidth, int editBoxHeight) {
        super(offset, spriteLocation, animationMode);
        this.color = color;
        this.fontLocation = fontLocation;
        this.orientation = orientation;
        this.width = width;
        this.height = height;
        this.editBoxWidth = editBoxWidth;
        this.editBoxHeight = editBoxHeight;
    }

    public Searchbar() {
        super(new Vector2i(), DEFAULT_SEARCHBAR_LOCATION, AnimationMode.NOT_ANIMATED);
    }

    public Searchbar color(@Nullable SimpleColor color) {
        this.color = color;
        return this;
    }

    public Searchbar font(@Nullable ResourceLocation fontLocation) {
        this.fontLocation = fontLocation;
        return this;
    }

    public Searchbar orientation(ElementOrientation orientation) {
        this.orientation = orientation;
        return this;
    }

    public Searchbar width(int width) {
        this.width = width;
        return this;
    }

    public Searchbar height(int height) {
        this.height = height;
        return this;
    }

    public Searchbar editBoxWidth(int editBoxWidth) {
        this.editBoxWidth = editBoxWidth;
        return this;
    }

    public Searchbar editBoxHeight(int editBoxHeight) {
        this.editBoxHeight = editBoxHeight;
        return this;
    }

    public @Nullable SimpleColor getColor() {
        return color;
    }

    @Nullable
    public ResourceLocation getFontLocation() {
        return fontLocation;
    }

    public ElementOrientation getOrientation() {
        return orientation;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getEditBoxWidth() {
        return editBoxWidth;
    }

    public int getEditBoxHeight() {
        return editBoxHeight;
    }
}