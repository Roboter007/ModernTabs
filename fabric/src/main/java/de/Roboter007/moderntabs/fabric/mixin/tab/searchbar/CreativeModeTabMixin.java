package de.Roboter007.moderntabs.fabric.mixin.tab.searchbar;

import de.Roboter007.moderntabs.platform.SearchbarPlatform;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.*;

@Mixin(value = CreativeModeTab.class, priority = 500)
public class CreativeModeTabMixin implements SearchbarPlatform {

    @Mutable
    @Shadow
    @Final
    private CreativeModeTab.Type type;

    @Unique
    public int moderntabs$searchbarLength = 89;

    @Unique
    private CreativeModeTab.Type moderntabs$originalType = null;

    @Override
    public void moderntabs$setSearchbarEnabled(boolean hasSearchbar) {
        if (this.moderntabs$originalType == null) {
            this.moderntabs$originalType = this.type;
        }
        if (hasSearchbar) {
            if (this.type == CreativeModeTab.Type.CATEGORY) {
                this.type = CreativeModeTab.Type.SEARCH;
            }
        } else {
            this.type = this.moderntabs$originalType;
        }
    }

    @Override
    public boolean moderntabs$hasSearchbar() {
        return this.type == CreativeModeTab.Type.SEARCH;
    }

    @Override
    public void moderntabs$setSearchbarEditBoxWidth(int searchbarLength) {
        this.moderntabs$searchbarLength = searchbarLength;
    }

    @Override
    public int moderntabs$getSearchbarEditBoxWidth() {
        return this.moderntabs$searchbarLength;
    }

}
