package de.Roboter007.moderntabs.neoforge.kubejs;

import de.Roboter007.moderntabs.tab.icon.TabIcon;
import net.minecraft.resources.ResourceLocation;

public class KubeJsTabIcon extends TabIcon {

    public TabIcon location(String spriteId) {
        return this.location(ResourceLocation.parse(spriteId));
    }
}
