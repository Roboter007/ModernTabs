package de.Roboter007.moderntabs.neoforge.kubejs;

import de.Roboter007.moderntabs.tab.background.TabBackground;
import net.minecraft.resources.ResourceLocation;

public class KubeJsTabBackground extends TabBackground {

    public TabBackground backgroundLocation(String backgroundLocationId) {
        return this.backgroundLocation(ResourceLocation.parse(backgroundLocationId));
    }
}
