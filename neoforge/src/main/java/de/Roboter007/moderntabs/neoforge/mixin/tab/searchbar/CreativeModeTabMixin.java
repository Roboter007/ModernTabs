package de.Roboter007.moderntabs.neoforge.mixin.tab.searchbar;

import de.Roboter007.moderntabs.platform.SearchbarPlatform;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.*;

@Mixin(value = CreativeModeTab.class, priority = 500)
public class CreativeModeTabMixin implements SearchbarPlatform {

    @Mutable
    @Shadow
    @Final
    private boolean hasSearchBar;

    @Mutable
    @Shadow
    @Final
    private int searchBarWidth;

    @Mutable
    @Shadow
    @Final
    private CreativeModeTab.Type type;

    @Unique
    private boolean moderntabs$originalsSaved = false;
    @Unique
    private boolean moderntabs$originalHasSearchBar;
    @Unique
    private int moderntabs$originalSearchBarWidth;
    @Unique
    private CreativeModeTab.Type moderntabs$originalType;

    @Override
    public void moderntabs$setSearchbarEnabled(boolean hasSearchbar) {
        if (!this.moderntabs$originalsSaved) {
            this.moderntabs$originalHasSearchBar = this.hasSearchBar;
            this.moderntabs$originalSearchBarWidth = this.searchBarWidth;
            this.moderntabs$originalType = this.type;
            this.moderntabs$originalsSaved = true;
        }

        if (hasSearchbar) {
            this.hasSearchBar = true;
            this.type = CreativeModeTab.Type.SEARCH;
        } else {
            this.hasSearchBar = this.moderntabs$originalHasSearchBar;
            this.searchBarWidth = this.moderntabs$originalSearchBarWidth;
            this.type = this.moderntabs$originalType;
        }
    }

    @Override
    public boolean moderntabs$hasSearchbar() {
        return this.hasSearchBar;
    }

    @Override
    public void moderntabs$setSearchbarEditBoxWidth(int searchbarLength) {
        this.searchBarWidth = searchbarLength;
    }

    @Override
    public int moderntabs$getSearchbarEditBoxWidth() {
        return this.searchBarWidth;
    }
}