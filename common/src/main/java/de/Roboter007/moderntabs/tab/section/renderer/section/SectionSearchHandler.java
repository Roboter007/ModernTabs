package de.Roboter007.moderntabs.tab.section.renderer.section;

import de.Roboter007.moderntabs.tab.content.Content;
import de.Roboter007.moderntabs.tab.extensions.CreativeModeTabExtension;
import de.Roboter007.moderntabs.tab.section.Section;
import de.Roboter007.moderntabs.util.SectionUtil;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackLinkedSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;

public class SectionSearchHandler {

    public static final Map<CreativeModeTab, Object2IntOpenHashMap<ResourceLocation>> SECTIONS = new IdentityHashMap<>();
    public static final Map<CreativeModeTab, Integer> TOTAL_ROWS = new IdentityHashMap<>();
    protected static final Map<CreativeModeTab, Set<ResourceLocation>> SEARCH_COLLAPSED = new IdentityHashMap<>();

    public static void clearTabCache(CreativeModeTab tab) {
        SECTIONS.remove(tab);
        TOTAL_ROWS.remove(tab);
        SEARCH_COLLAPSED.remove(tab);
    }

    public static void processItems(CreativeModeTab tab, Collection<ItemStack> originalDisplayItems, Consumer<ItemStack> layoutItems, Consumer<ItemStack> contentItems, Consumer<ItemStack> searchItems) {
        CreativeModeTabExtension tabExtension = (CreativeModeTabExtension) tab;

        Object2IntOpenHashMap<ResourceLocation> yValues = new Object2IntOpenHashMap<>();
        SECTIONS.put(tab, yValues);
        SEARCH_COLLAPSED.remove(tab);

        if(tabExtension.moderntabs$hasCustomTabContent()) {
            Content content = tabExtension.moderntabs$getCustomTabContent();

            List<ItemStack> unassigned = content.getResolvedContent();
            if(!tabExtension.moderntabs$isOverwritingDefaultContent()) {
                List<ItemStack> originalItems = originalDisplayItems.stream().toList();
                if(unassigned.isEmpty()) {
                    unassigned = originalItems;
                } else {
                    unassigned.addAll(originalItems);
                }
            }

            int y = 0;

            if (unassigned != null && !unassigned.isEmpty()) {
                int count = countLeftoverItems(true, unassigned, layoutItems, contentItems, searchItems, content);
                y = (count + 8) / 9;
                padToFullRow(count, layoutItems);
            }

            List<Section> sections = SectionUtil.getSectionsFromTab(tab);

            if (!sections.isEmpty()) {
                int totalRows = layoutSections(sections, y, yValues, layoutItems, section -> countLeftoverItems(!SectionUtil.sectionCollapsed(section), section.getContent().getResolvedContent(), layoutItems, contentItems, searchItems, content));
                TOTAL_ROWS.put(tab, totalRows);
            }
        }
    }

    @Nullable
    public static List<ItemStack> layoutSearchResults(CreativeModeTab tab, List<ItemStack> results) {
        CreativeModeTabExtension tabExtension = (CreativeModeTabExtension) tab;
        List<Section> sections = SectionUtil.getSectionsFromTab(tab);

        Set<ItemStack> assigned = ItemStackLinkedSet.createTypeAndComponentsSet();
        HashMap<Section, List<ItemStack>> matches = new HashMap<>();

        for (Section section : sections) {
            Set<ItemStack> sectionContent = ItemStackLinkedSet.createTypeAndComponentsSet();
            sectionContent.addAll(section.getContent().getResolvedContent());
            assigned.addAll(sectionContent);

            List<ItemStack> contentMatches = new ArrayList<>();
            for (ItemStack stack : results) {
                if (sectionContent.contains(stack)) {
                    contentMatches.add(stack);
                }
            }
            matches.put(section, contentMatches);
        }

        List<ItemStack> unassigned = getUnassignedItems(sections, results);
        for (ItemStack stack : results) {
            if (!assigned.contains(stack)) {
                unassigned.add(stack);
            }
        }

        List<ItemStack> layout = new ArrayList<>();
        Object2IntOpenHashMap<ResourceLocation> yValues = new Object2IntOpenHashMap<>();
        Set<ResourceLocation> collapsed = new HashSet<>();

        int y = 0;
        if (!unassigned.isEmpty()) {
            layout.addAll(unassigned);
            y = (unassigned.size() + 8) / 9;
            padToFullRow(unassigned.size(), layout::add);
        }

        int totalRows = layoutSections(sections, y, yValues, layout::add, section -> {
            ResourceLocation id = SectionUtil.getId(section);
            List<ItemStack> sectionMatches = matches.getOrDefault(section, List.of());

            if (sectionMatches.isEmpty() && SectionUtil.isCollapsible(section)) {
                collapsed.add(id);
                return 0;
            } else {
                layout.addAll(sectionMatches);
                return sectionMatches.size();
            }
        });

        SECTIONS.put(tab, yValues);
        TOTAL_ROWS.put(tab, totalRows);
        SEARCH_COLLAPSED.put(tab, collapsed);
        return layout;
    }

    private static List<ItemStack> getUnassignedItems(List<Section> sections, List<ItemStack> results) {
        List<ItemStack> unassigned = new ArrayList<>(results);
        if(!sections.isEmpty()) {
            for (Section section : sections) {
                unassigned.removeIf(stack -> section.getContent().getResolvedContent().contains(stack));
            }
        }
        return unassigned;
    }

    private static int layoutSections(List<Section> sections, int startRow, Object2IntOpenHashMap<ResourceLocation> yValues, Consumer<ItemStack> layoutItems, ToIntFunction<Section> emitItems) {
        int y = startRow;

        for (int i = 0; i < 9; i++) {
            layoutItems.accept(ItemStack.EMPTY);
        }

        for (int index = 0; index < sections.size(); index++) {
            Section section = sections.get(index);
            int itemCount = emitItems.applyAsInt(section);

            yValues.put(SectionUtil.getId(section), y);
            y += (itemCount + 8) / 9 + 1;

            if (index != sections.size() - 1) {
                int padding = 9 - itemCount % 9;
                if (padding < 9) {
                    padding += 9;
                }
                for (int i = 0; i < padding; i++) {
                    layoutItems.accept(ItemStack.EMPTY);
                }
            }
        }
        return y;
    }

    private static int countLeftoverItems(boolean extended, Collection<ItemStack> stacks, Consumer<ItemStack> layoutItems, Consumer<ItemStack> contentItems, Consumer<ItemStack> searchItems, Content content) {
        int count = 0;
        for (ItemStack stack : stacks) {
            Content.ItemVisibility itemVisibility = visibilityOf(stack, content);
            if (itemVisibility == Content.ItemVisibility.INVISIBLE) {
                continue;
            }

            searchItems.accept(stack);
            if (itemVisibility == Content.ItemVisibility.SEARCH_ONLY) {
                continue;
            }

            contentItems.accept(stack);
            if (extended) {
                layoutItems.accept(stack);
                count++;
            }
        }
        return count;
    }

    @Nullable
    private static Content.ItemVisibility visibilityOf(ItemStack stack, Content content) {
        ResourceLocation itemLocation = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return content.getItemVisibilityMap().get(itemLocation);
    }

    private static void padToFullRow(int count, Consumer<ItemStack> layoutItems) {
        int remainder = count % 9;
        if (remainder != 0) {
            for (int i = 0; i < 9 - remainder; i++) {
                layoutItems.accept(ItemStack.EMPTY);
            }
        }
    }

    public static boolean isSearching(CreativeModeTab tab) {
        return SEARCH_COLLAPSED.containsKey(tab);
    }
}
