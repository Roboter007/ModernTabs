package de.Roboter007.moderntabs.tab.extensions;

import de.Roboter007.moderntabs.tab.background.TabBackground;
import de.Roboter007.moderntabs.tab.button.TabButton;
import de.Roboter007.moderntabs.tab.content.Content;
import de.Roboter007.moderntabs.tab.searchbar.Searchbar;
import de.Roboter007.moderntabs.tab.title.CustomTabTitle;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public interface CreativeModeTabExtension {

    // boolean options
    void moderntabs$setSectionsEnabled(boolean sectionsEnabled);
    boolean moderntabs$hasCustomSections();

    void moderntabs$setAllowLessVisibleRows(boolean allowLessVisibleRows);
    boolean moderntabs$doesAllowLessVisibleRows();

    void moderntabs$setOverwritingDefaultContent(boolean overwritesDefaultContent);
    boolean moderntabs$isOverwritingDefaultContent();

    // tab background color
    TabBackground moderntabs$getBackground();
    void moderntabs$setBackground(TabBackground background);
    default boolean moderntabs$hasCustomBackground() {
        return moderntabs$getBackground() != null;
    }

    // tab button
    void moderntabs$setCustomTabButton(TabButton tabButton);
    TabButton moderntabs$getCustomTabButton();
    default boolean moderntabs$hasCustomTabButton() {
        return moderntabs$getCustomTabButton() != null;
    }

    // tab titles
    void moderntabs$setCustomTabTitel(CustomTabTitle<?> customTabTitel);
    CustomTabTitle<?> moderntabs$getCustomTabTitel();
    default boolean moderntabs$hasCustomTabTitelRendering() {
        return moderntabs$getCustomTabTitel() != null;
    }

    // searchbar
    Searchbar moderntabs$getCustomSearchbar();
    void moderntabs$setCustomSearchbar(Searchbar searchbar);
    boolean moderntabs$hasCustomSearchbar();

    // filler
    ResourceLocation moderntabs$getFiller();
    void moderntabs$setFiller(ResourceLocation fillerLocation);
    default boolean moderntabs$hasFiller() {
        return moderntabs$getFiller() != null;
    }

    // scrollbar
    ResourceLocation moderntabs$getCustomScroller();
    void moderntabs$setCustomScroller(ResourceLocation scrollerLocation);
    default boolean moderntabs$hasCustomScroller() {
        return moderntabs$getCustomScroller() != null;
    }

    // sections
    List<ResourceLocation> moderntabs$getSections();
    void moderntabs$setSections(List<ResourceLocation> sections);

    // tab content
    Content moderntabs$getCustomTabContent();
    void moderntabs$setCustomTabContent(Content tabContent);
    default boolean moderntabs$hasCustomTabContent() {
        return moderntabs$getCustomTabContent() != null;
    }

}
