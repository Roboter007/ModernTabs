package de.Roboter007.moderntabs.tab.content;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.util.CodecUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackLinkedSet;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Content {

    public static final Codec<Content> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ItemStack.CODEC.listOf().optionalFieldOf("items", new ArrayList<>()).forGetter(Content::getItemContent),
            CodecUtil.ITEM_TAG_CODEC.listOf().optionalFieldOf("tags", new ArrayList<>()).forGetter(Content::getTags)
    ).apply(instance, Content::new));


    private List<ItemStack> itemContent = new ArrayList<>();
    private List<TagKey<Item>> tags = new ArrayList<>();

    private List<ItemStack> resolvedContent = null;

    public Content(List<ItemStack> items, List<TagKey<Item>> tags) {
        this.itemContent = items;
        this.tags = tags;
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


    public List<ItemStack> getItemContent() {
        return itemContent;
    }

    public List<TagKey<Item>> getTags() {
        return tags;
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

}
