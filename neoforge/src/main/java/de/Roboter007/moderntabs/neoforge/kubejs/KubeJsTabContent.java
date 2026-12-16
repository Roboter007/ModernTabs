package de.Roboter007.moderntabs.neoforge.kubejs;

import de.Roboter007.moderntabs.ModernTabs;
import de.Roboter007.moderntabs.tab.content.Content;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;

public class KubeJsTabContent extends Content {

    public Content addTag(String tag) {
        String id = tag.startsWith("#") ? tag.substring(1) : tag;
        ResourceLocation location = ResourceLocation.tryParse(id);
        if(location != null) {
            return this.addTag(TagKey.create(Registries.ITEM, location));
        } else {
            ModernTabs.LOGGER.error("Invalid item tag id '{}'", tag);
            return this;
        }
    }

    //ToDo:
    public Content addItem(String stack) {
        return this.addItem(stack);
    }
}
