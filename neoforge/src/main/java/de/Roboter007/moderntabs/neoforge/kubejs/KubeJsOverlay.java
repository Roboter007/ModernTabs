package de.Roboter007.moderntabs.neoforge.kubejs;

import de.Roboter007.moderntabs.tab.section.decoration.Overlay;
import net.minecraft.resources.ResourceLocation;

public class KubeJsOverlay extends Overlay {

    public Overlay sprite(String spriteId) {
        return this.sprite(ResourceLocation.parse(spriteId));
    }
}
