package de.Roboter007.moderntabs.neoforge.kubejs;

import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.tab.scrollbar.Scrollbar;
import de.Roboter007.moderntabs.tab.section.states.AnimationMode;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector2i;

public class KubeJsScrollbar extends Scrollbar {

    public KubeJsScrollbar(Vector2i offset, ResourceLocation spriteLocation, SimpleColor color, AnimationMode animationMode) {
        super(offset, spriteLocation, color, animationMode);
    }

    public Scrollbar spriteLocation(String spriteLocation) {
        return this.spriteLocation(ResourceLocation.parse(spriteLocation));
    }
}
