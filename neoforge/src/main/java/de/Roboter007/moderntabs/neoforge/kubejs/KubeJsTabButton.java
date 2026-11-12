package de.Roboter007.moderntabs.neoforge.kubejs;

import de.Roboter007.moderntabs.tab.button.TabButton;
import net.minecraft.resources.ResourceLocation;

public class KubeJsTabButton extends TabButton {

    public TabButton tabButtonSpritesLocation(String spriteFolderId) {
        return this.tabButtonSpritesLocation(ResourceLocation.parse(spriteFolderId));
    }
}
