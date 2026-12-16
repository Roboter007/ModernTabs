package de.Roboter007.moderntabs.tab.content;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.util.CodecUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackLinkedSet;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class Content {

    public static final Codec<Content> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ItemStack.CODEC.listOf().optionalFieldOf("items", new ArrayList<>()).forGetter(Content::getItemContent),
            CodecUtil.ITEM_TAG_CODEC.listOf().optionalFieldOf("tags", new ArrayList<>()).forGetter(Content::getTags),
            CodecUtil.ITEM_VISIBILITY_MAP_CODEC.optionalFieldOf("visibility", new HashMap<>()).forGetter(Content::getItemVisibilityMap)
    ).apply(instance, Content::new));


    private List<ItemStack> itemContent = new ArrayList<>();
    private List<TagKey<Item>> tags = new ArrayList<>();

    private HashMap<ResourceLocation, ItemVisibility> itemVisibilityMap = new HashMap<>();
    //private Map<Item, Function<Item, ItemStack>> itemTransforms = new HashMap<>();

    private List<ItemStack> resolvedContent = null;

    public Content(List<ItemStack> items, List<TagKey<Item>> tags, HashMap<ResourceLocation, ItemVisibility> itemVisibility) {
        this.itemContent = items;
        this.tags = tags;
        this.itemVisibilityMap = itemVisibility;
    }

    public Content() {}


    public Content content(List<ItemStack> tabContent) {
        this.itemContent = tabContent;
        return this;
    }

    public Content addTag(TagKey<Item> tag) {
        this.tags.add(tag);
        this.resolvedContent = null;
        return this;
    }

    public Content addItem(ItemStack stack) {
        this.itemContent.add(stack);
        return this;
    }

    public Content removeItem(ItemStack stack) {
        this.itemContent.remove(stack);
        return this;
    }

    public void visibilityMap(HashMap<ResourceLocation, ItemVisibility> itemVisibilityMap) {
        this.itemVisibilityMap = itemVisibilityMap;
    }

    public void setVisibility(ItemLike item, ItemVisibility type) {
        itemVisibilityMap.put(BuiltInRegistries.ITEM.getKey(item.asItem()), type);
    }

    public void setVisibility(ResourceLocation itemLocation, ItemVisibility type) {
        itemVisibilityMap.put(itemLocation, type);
    }


    public List<ItemStack> getItemContent() {
        return itemContent;
    }

    public List<TagKey<Item>> getTags() {
        return tags;
    }

    public HashMap<ResourceLocation, ItemVisibility> getItemVisibilityMap() {
        return itemVisibilityMap;
    }

    public List<ItemStack> refreshResolvedContent() {
        List<ItemStack> resolved;
        if (this.tags.isEmpty()) {
            resolved = this.itemContent;
        } else {
            Set<ItemStack> unique = ItemStackLinkedSet.createTypeAndComponentsSet();
            unique.addAll(this.itemContent);
            for (TagKey<Item> tag : this.tags) {
                BuiltInRegistries.ITEM.getTag(tag).ifPresent(items -> {
                    for (Holder<Item> holder : items) {
                        unique.add(holder.value().getDefaultInstance());
                    }
                });
            }
            resolved = new ArrayList<>(unique);
        }
        this.resolvedContent = resolved;
        return resolved;
    }

    public List<ItemStack> getResolvedContent() {
        List<ItemStack> cached = this.resolvedContent;
        return cached != null ? cached : this.refreshResolvedContent();
    }

    /*public static void setStackTransform(ItemLike item, Function<Item, ItemStack> transform) {
        STACK_TRANSFORM.put(item.asItem(), transform);
    }

    public static ItemStack applyTransform(ItemStack stack) {
        final Function<Item, ItemStack> transform = STACK_TRANSFORM.get(stack.getItem());
        return transform == null ? stack : transform.apply(stack.getItem());
    }*/

    public enum ItemVisibility implements StringRepresentable {
        INVISIBLE,
        SEARCH_ONLY;

        @Override
        @NotNull
        public String getSerializedName() {
            return this.name().toLowerCase();
        }
    }

}
