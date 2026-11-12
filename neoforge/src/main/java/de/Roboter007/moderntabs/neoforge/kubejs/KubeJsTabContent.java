package de.Roboter007.moderntabs.neoforge.kubejs;

import de.Roboter007.moderntabs.tab.content.TabContent;
import net.minecraft.resources.ResourceLocation;

public class KubeJsTabContent extends TabContent {

    public TabContent addSection(String sectionId) {
        return this.addSection(ResourceLocation.parse(sectionId));
    }

    public TabContent removeSection(String sectionId) {
        return this.addSection(ResourceLocation.parse(sectionId));
    }
}
