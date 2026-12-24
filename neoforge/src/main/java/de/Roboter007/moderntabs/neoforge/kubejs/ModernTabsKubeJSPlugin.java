package de.Roboter007.moderntabs.neoforge.kubejs;

import de.Roboter007.moderntabs.ModernTabs;
import de.Roboter007.moderntabs.color.ColorPresets;
import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.tab.section.Section;
import de.Roboter007.moderntabs.tab.section.states.AnimationMode;
import de.Roboter007.moderntabs.tab.title.AuraTabTitle;
import de.Roboter007.moderntabs.tab.title.CustomTabTitle;
import de.Roboter007.moderntabs.tab.title.SpriteTabTitle;
import de.Roboter007.moderntabs.tab.section.states.ElementOrientation;
import de.Roboter007.moderntabs.color.ComplexColor;
import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.script.BindingRegistry;

public class ModernTabsKubeJSPlugin implements KubeJSPlugin {

    @Override
    public void registerBindings(BindingRegistry bindings) {
        // ModernTabs bindings in KubeJs
        bindings.add("ModernTabs", ModernTabs.class);
        bindings.add("TabDesign", KubeJsTabDesign.class);
        bindings.add("ElementOrientation", ElementOrientation.class);
        bindings.add("ComplexColor", ComplexColor.class);
        bindings.add("SimpleColor", SimpleColor.class);
        bindings.add("ColorPresets", ColorPresets.class);
        bindings.add("AuraTabTitle", AuraTabTitle.class);
        bindings.add("SpriteTabTitle", SpriteTabTitle.class);
        bindings.add("CustomTabTitle", CustomTabTitle.class);
        bindings.add("TabBackground", KubeJsTabBackground.class);
        bindings.add("TabButton", KubeJsTabButton.class);
        bindings.add("TabIcon", KubeJsTabIcon.class);
        bindings.add("Searchbar", KubeJsSearchbar.class);
        bindings.add("Scrollbar", KubeJsScrollbar.class);
        bindings.add("Banner", KubeJsBanner.class);
        bindings.add("Overlay", KubeJsOverlay.class);
        bindings.add("AnimationMode", AnimationMode.class);
        bindings.add("Section", Section.class);
        bindings.add("Content", KubeJsTabContent.class);
    }
}