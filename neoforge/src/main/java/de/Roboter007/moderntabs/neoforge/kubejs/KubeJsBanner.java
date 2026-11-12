package de.Roboter007.moderntabs.neoforge.kubejs;

import de.Roboter007.moderntabs.tab.section.decoration.Banner;
import net.minecraft.resources.ResourceLocation;

public class KubeJsBanner extends Banner {

    public Banner sprite(String spriteId) {
        return this.sprite(ResourceLocation.parse(spriteId));
    }
}
