package de.Roboter007.moderntabs.tab.icon;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.tab.AnimatableTabElement;
import de.Roboter007.moderntabs.tab.TabElement;
import de.Roboter007.moderntabs.tab.button.TabButton;
import de.Roboter007.moderntabs.tab.section.states.AnimationMode;
import de.Roboter007.moderntabs.util.CodecUtil;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector2i;

import java.util.Optional;

import static de.Roboter007.moderntabs.util.CodecUtil.nullable;

public class TabIcon extends AnimatableTabElement<TabIcon> {

    public static final Codec<TabIcon> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            CodecUtil.VECTOR2I_CODEC.optionalFieldOf("offset", new Vector2i()).forGetter(TabIcon::getOffset),
            ResourceLocation.CODEC.optionalFieldOf("location").forGetter(nullable(TabIcon::getSpriteLocation)),
            StringRepresentable.fromEnum(AnimationMode::values).optionalFieldOf("animation_mode", AnimationMode.NOT_ANIMATED).forGetter(TabIcon::getAnimationMode),
            ItemStack.CODEC.optionalFieldOf("itemStack").forGetter(nullable(TabIcon::getItemStack)),
            Codec.INT.optionalFieldOf("width", 16).forGetter(TabIcon::getWidth),
            Codec.INT.optionalFieldOf("height", 16).forGetter(TabIcon::getHeight)
    ).apply(instance, TabIcon::codec));

    private ItemStack itemStack = null;
    private int width = 16;
    private int height = 16;

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    private static TabIcon codec(Vector2i offset, Optional<ResourceLocation> location, AnimationMode animationMode, Optional<ItemStack> itemStack, Integer width, Integer height) {
        return new TabIcon(offset, location.orElse(null), animationMode, itemStack.orElse(null), width, height);
    }

    public TabIcon(Vector2i offset, ResourceLocation spriteLocation, AnimationMode animationMode, ItemStack itemStack, int width, int height) {
        super(offset, spriteLocation, animationMode);
        this.itemStack = itemStack;
        this.width = width;
        this.height = height;
    }

    public TabIcon() {
        super(new Vector2i(), null, AnimationMode.NOT_ANIMATED);
    }

    public TabIcon animationMode(AnimationMode animationMode) {
        this.animationMode = animationMode;
        return this;
    }

    public TabIcon itemStack(ItemStack iconStack) {
        this.itemStack = iconStack;
        return this;
    }

    public TabIcon width(int width) {
        this.width = width;
        return this;
    }

    public TabIcon height(int height) {
        this.height = height;
        return this;
    }

    public ItemStack getItemStack() {
        return itemStack;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
