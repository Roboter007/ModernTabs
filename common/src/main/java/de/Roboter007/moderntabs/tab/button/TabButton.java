package de.Roboter007.moderntabs.tab.button;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.ModernTabs;
import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.tab.AnimatableTabElement;
import de.Roboter007.moderntabs.tab.background.TabBackground;
import de.Roboter007.moderntabs.tab.icon.TabIcon;
import de.Roboter007.moderntabs.tab.section.states.AnimationMode;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.CreativeModeTab;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

import static de.Roboter007.moderntabs.util.CodecUtil.nullable;

public class TabButton {

    public static final Codec<TabButton> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ResourceLocation.CODEC.optionalFieldOf("spritesLocation").forGetter(nullable(TabButton::getSpritesLocation)),
            SimpleColor.CODEC.optionalFieldOf("color").forGetter(nullable(TabButton::getColor)),
            StringRepresentable.fromEnum(AnimationMode::values).optionalFieldOf("animation_mode", AnimationMode.NOT_ANIMATED).forGetter(TabButton::getAnimationMode),
            TabIcon.CODEC.optionalFieldOf("icon").forGetter(nullable(TabButton::getIcon))
    ).apply(instance, TabButton::codec));

    private ResourceLocation spritesLocation = null;
    private SimpleColor color = null;
    private AnimationMode animationMode = AnimationMode.NOT_ANIMATED;

    private TabIcon icon = null;

    private TabButtonSprite[] tabButtonSprites = null;

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    private static TabButton codec(Optional<ResourceLocation> spritesLocation, Optional<SimpleColor> color, AnimationMode animationMode, Optional<TabIcon> icon) {
        return new TabButton(spritesLocation.orElse(null), color.orElse(null), animationMode, icon.orElse(null));
    }

    public TabButton(ResourceLocation spritesLocation, SimpleColor color, AnimationMode animationMode, TabIcon icon) {
        this.spritesLocation = spritesLocation;
        this.color = color;
        this.animationMode = animationMode;
        this.icon = icon;
        updateTabButtonStates();
    }

    public TabButton() {
        updateTabButtonStates();
    }

    public TabButton tabButtonSpritesLocation(ResourceLocation spritesLocation) {
        this.spritesLocation = spritesLocation;
        updateTabButtonStates();
        return this;
    }

    public TabButton color(SimpleColor color) {
        this.color = color;
        return this;
    }

    public TabButton animationMode(AnimationMode animationMode) {
        this.animationMode = animationMode;
        return this;
    }

    public TabButton icon(TabIcon icon) {
        this.icon = icon;
        return this;
    }

    public ResourceLocation getSpritesLocation() {
        return spritesLocation;
    }

    public SimpleColor getColor() {
        return color;
    }

    public AnimationMode getAnimationMode() {
        return animationMode;
    }

    public TabIcon getIcon() {
        return icon;
    }

    public boolean hasCustomIcon() {
        return this.icon != null;
    }

    public boolean hasCustomTabButtonSprite() {
        return this.spritesLocation != null;
    }


    public void updateTabButtonStates() {
        this.tabButtonSprites = new TabButtonSprite[]{
                new TabButtonSprite(spritesLocation, CreativeModeTab.Row.TOP, TabButtonSprite.Column.LEFT, TabButtonSprite.Selection.SELECTED),
                new TabButtonSprite(spritesLocation, CreativeModeTab.Row.TOP, TabButtonSprite.Column.LEFT, TabButtonSprite.Selection.UNSELECTED),
                new TabButtonSprite(spritesLocation, CreativeModeTab.Row.TOP, TabButtonSprite.Column.MIDDLE, TabButtonSprite.Selection.SELECTED),
                new TabButtonSprite(spritesLocation, CreativeModeTab.Row.TOP, TabButtonSprite.Column.MIDDLE, TabButtonSprite.Selection.UNSELECTED),
                new TabButtonSprite(spritesLocation, CreativeModeTab.Row.BOTTOM, TabButtonSprite.Column.LEFT, TabButtonSprite.Selection.SELECTED),
                new TabButtonSprite(spritesLocation, CreativeModeTab.Row.BOTTOM, TabButtonSprite.Column.LEFT, TabButtonSprite.Selection.UNSELECTED),
                new TabButtonSprite(spritesLocation, CreativeModeTab.Row.BOTTOM, TabButtonSprite.Column.MIDDLE, TabButtonSprite.Selection.SELECTED),
                new TabButtonSprite(spritesLocation, CreativeModeTab.Row.BOTTOM, TabButtonSprite.Column.MIDDLE, TabButtonSprite.Selection.UNSELECTED)
        };
    }

    @NotNull
    public TabButtonSprite get(CreativeModeTab.Row row, TabButtonSprite.Column column, TabButtonSprite.Selection selection) {
        if(tabButtonSprites != null) {
            for (TabButtonSprite iconBackground : tabButtonSprites) {
                if (iconBackground.row().equals(row) && iconBackground.column().equals(column) && iconBackground.selection().equals(selection)) {
                    return iconBackground;
                }
            }
        }
        ModernTabs.LOGGER.warn("Failed to look up the tab button sprite - row: {}, column: {}, selectionState: {}", row.name(), column.name(), selection.name());
        return new TabButtonSprite(row, column, selection);
    }
}
