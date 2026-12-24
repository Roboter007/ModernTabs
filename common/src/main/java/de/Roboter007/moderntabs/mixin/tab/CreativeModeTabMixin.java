package de.Roboter007.moderntabs.mixin.tab;

import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.tab.background.TabBackground;
import de.Roboter007.moderntabs.tab.button.TabButton;
import de.Roboter007.moderntabs.tab.content.Content;
import de.Roboter007.moderntabs.tab.extensions.CreativeModeTabExtension;
import de.Roboter007.moderntabs.platform.SearchbarPlatform;
import de.Roboter007.moderntabs.tab.scrollbar.Scrollbar;
import de.Roboter007.moderntabs.tab.searchbar.Searchbar;
import de.Roboter007.moderntabs.tab.title.CustomTabTitle;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.*;

import java.util.ArrayList;
import java.util.List;

@Mixin(CreativeModeTab.class)
public class CreativeModeTabMixin implements CreativeModeTabExtension {

    @Shadow
    @Mutable
    ResourceLocation backgroundTexture;

    @Unique
    public boolean moderntabs$sectionsEnabled = false;
    @Unique
    public boolean moderntabs$allowLessVisibleRows = false;
    @Unique
    public boolean moderntabs$overwritesDefaultContent = false;
    @Unique
    public SimpleColor moderntabs$color = null;
    @Unique
    public TabBackground moderntabs$background = null;
    @Unique
    public TabButton moderntabs$tabButton = null;
    @Unique
    public CustomTabTitle<?> moderntabs$customTabTitel = null;
    @Unique
    public Searchbar moderntabs$searchbar = null;
    @Unique
    public ResourceLocation moderntabs$filler = null;
    @Unique
    public Scrollbar moderntabs$scrollbar = null;
    @Unique
    public List<ResourceLocation> moderntabs$sections = new ArrayList<>();
    @Unique
    public Content moderntabs$tabContent = null;

    @Override
    public void moderntabs$setSectionsEnabled(boolean sectionsEnabled) {
        this.moderntabs$sectionsEnabled = sectionsEnabled;
    }

    @Override
    public boolean moderntabs$hasCustomSections() {
        return moderntabs$sectionsEnabled;
    }

    @Override
    public void moderntabs$setAllowLessVisibleRows(boolean allowLessVisibleRows) {
        this.moderntabs$allowLessVisibleRows = allowLessVisibleRows;
    }

    @Override
    public boolean moderntabs$doesAllowLessVisibleRows() {
        return moderntabs$allowLessVisibleRows;
    }

    @Override
    public void moderntabs$setOverwritingDefaultContent(boolean overwritesDefaultContent) {
        this.moderntabs$overwritesDefaultContent = overwritesDefaultContent;
    }

    @Override
    public boolean moderntabs$isOverwritingDefaultContent() {
        return this.moderntabs$overwritesDefaultContent;
    }

    @Override
    public SimpleColor moderntabs$getColor() {
        return this.moderntabs$color;
    }

    @Override
    public void moderntabs$setColor(SimpleColor color) {
        this.moderntabs$color = color;
    }

    @Override
    public TabBackground moderntabs$getBackground() {
        return this.moderntabs$background;
    }

    @Override
    public void moderntabs$setBackground(TabBackground background) {
        this.moderntabs$background = background;
        if(this.moderntabs$hasCustomBackground() && this.moderntabs$background.hasCustomBackgroundLocation()) {
            this.backgroundTexture = this.moderntabs$background.getBackgroundLocation();
        }
    }

    @Override
    public void moderntabs$setCustomTabButton(TabButton tabButton) {
        this.moderntabs$tabButton = tabButton;
    }

    @Override
    public TabButton moderntabs$getCustomTabButton() {
        return this.moderntabs$tabButton;
    }

    @Override
    public void moderntabs$setCustomTabTitel(CustomTabTitle<?> customTabTitel) {
        this.moderntabs$customTabTitel = customTabTitel;
    }

    @Override
    public CustomTabTitle<?> moderntabs$getCustomTabTitel() {
        return moderntabs$customTabTitel;
    }

    @Override
    public Searchbar moderntabs$getCustomSearchbar() {
        SearchbarPlatform searchbarPlatform = (SearchbarPlatform) this;
        Searchbar searchbar = this.moderntabs$searchbar;

        if(searchbar != null) {
            return searchbar.editBoxWidth(searchbarPlatform.moderntabs$getSearchbarEditBoxWidth());
        } else {
            return null;
        }
    }

    @Override
    public void moderntabs$setCustomSearchbar(@Nullable Searchbar searchbar) {
        SearchbarPlatform searchbarPlatform = (SearchbarPlatform) this;
        searchbarPlatform.moderntabs$setSearchbarEnabled(searchbar != null);
        if(searchbar != null) {
            searchbarPlatform.moderntabs$setSearchbarEditBoxWidth(searchbar.getEditBoxWidth());
        }
        this.moderntabs$searchbar = searchbar;
    }

    @Override
    public boolean moderntabs$hasCustomSearchbar() {
        CreativeModeTab tab = (CreativeModeTab) (Object) this;
        SearchbarPlatform searchbarPlatform = (SearchbarPlatform) tab;
        return searchbarPlatform.moderntabs$hasSearchbar() && this.moderntabs$getCustomSearchbar() != null;
    }

    @Override
    public ResourceLocation moderntabs$getFiller() {
        return moderntabs$filler;
    }

    @Override
    public void moderntabs$setFiller(ResourceLocation fillerLocation) {
        this.moderntabs$filler = fillerLocation;
    }

    @Override
    public Scrollbar moderntabs$getScrollbar() {
        return moderntabs$scrollbar;
    }

    @Override
    public void moderntabs$setScrollbar(Scrollbar scrollerLocation) {
        this.moderntabs$scrollbar = scrollerLocation;
    }

    @Override
    public List<ResourceLocation> moderntabs$getSections() {
        return this.moderntabs$sections;
    }

    @Override
    public void moderntabs$setSections(List<ResourceLocation> sections) {
        this.moderntabs$sections = sections;
    }

    @Override
    public Content moderntabs$getCustomTabContent() {
        return this.moderntabs$tabContent;
    }

    @Override
    public void moderntabs$setCustomTabContent(Content tabContent) {
        this.moderntabs$tabContent = tabContent;
    }

}
