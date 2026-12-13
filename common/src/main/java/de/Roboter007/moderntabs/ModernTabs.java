package de.Roboter007.moderntabs;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.tab.background.TabBackground;
import de.Roboter007.moderntabs.tab.button.TabButton;
import de.Roboter007.moderntabs.tab.content.Content;
import de.Roboter007.moderntabs.tab.designs.TabDesignReloadListener;
import de.Roboter007.moderntabs.tab.extensions.CreativeModeTabExtension;
import de.Roboter007.moderntabs.platform.ModernTabsPlatform;
import de.Roboter007.moderntabs.tab.icon.TabIcon;
import de.Roboter007.moderntabs.tab.searchbar.Searchbar;
import de.Roboter007.moderntabs.tab.title.CustomTabTitle;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

import static de.Roboter007.moderntabs.util.CodecUtil.nullable;

// ToDo: improve tab content & section logic (targeted version: v1.8.1)
//  fix Bug with searchbar width that doesn't get reset in -> fabric <- when switching from a non default width tab to the generell search tab (targeted version: v1.8.1)
//  improve section toggle sprites (targeted version: v1.8.1)
//  add support for fully customizing the content of the tabs (targeted version: v1.9.0)
//  creative mode tab editor (targeted version: v2.0.0)
//  update to newer versions than 1.21.1 (targeted version: after v2.0.0)
//  expand the banner system to EMI/JEI (targeted version: after v2.0.0)
public class ModernTabs {

    public static final String MOD_ID = "moderntabs";
    public static final String MOD_NAME = "ModernTabs";
    public static final Logger LOGGER = LoggerFactory.getLogger(ModernTabs.MOD_ID);

    // Disabled by default
    private static boolean EXAMPLE_TAB_ENABLED = ModernTabsPlatform.get().isDevEnvironment();
    public static final TabDesignReloadListener TAB_DESIGN_RELOAD_LISTENER = new TabDesignReloadListener();

    private static final Map<ResourceLocation, TabDesign> TAB_DESIGN_MAP = new HashMap<>();

    public static void logWarning(String warning) {
        LOGGER.warn("[" + MOD_NAME + "]  {}", "Please report this bug to the mod author via Github - https://github.com/Roboter007/ModernTabs/issues");
        LOGGER.warn("[" + MOD_NAME + "]  {}", warning);
    }

    // Example Tab -> has to be enabled to work
    public static boolean isExampleTabEnabled() {
        return EXAMPLE_TAB_ENABLED;
    }

    public static void setExampleTabEnabled(boolean exampleTab) {
        ModernTabs.EXAMPLE_TAB_ENABLED = exampleTab;
    }

    // Utility
    public static ResourceLocation path(final String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    // no need for look up in Registry
    public static void configureTab(CreativeModeTab tab, TabDesign tabDesign) {
        tabDesign.apply(tab);
    }

    // needs to look up the instance for the CreativeModeTab in the registry
    public static void configureTab(ResourceLocation tabLocation, TabDesign tabDesign) {
        TAB_DESIGN_MAP.put(tabLocation, tabDesign);
    }

    public static void configureTab(String tabId, TabDesign tabDesign) {
        TAB_DESIGN_MAP.put(ResourceLocation.parse(tabId), tabDesign);
    }

    public static void applyTabDesigns() {
        for(Map.Entry<ResourceLocation, TabDesign> entry : TAB_DESIGN_MAP.entrySet()) {
            CreativeModeTab tab = BuiltInRegistries.CREATIVE_MODE_TAB.get(entry.getKey());
            TabDesign tabDesign = entry.getValue();
            tabDesign.apply(tab);
        }
    }

    public static void reload(Map<ResourceLocation, TabDesign> newEntries) {
        for(Map.Entry<ResourceLocation, TabDesign> entry : TAB_DESIGN_MAP.entrySet()) {
            ResourceLocation tabLocation = entry.getKey();
            CreativeModeTab tab = BuiltInRegistries.CREATIVE_MODE_TAB.get(tabLocation);
            if(tab != null) {
                if(!newEntries.containsKey(tabLocation)) {
                    new TabDesign().apply(tab);
                }
            }
        }

        for(Map.Entry<ResourceLocation, TabDesign> entry : newEntries.entrySet()) {
            ResourceLocation tabLocation = entry.getKey();
            CreativeModeTab tab = BuiltInRegistries.CREATIVE_MODE_TAB.get(tabLocation);
            if(tab != null) {
                TabDesign tabDesign = entry.getValue();
                tabDesign.apply(tab);
                if(!TAB_DESIGN_MAP.containsKey(tabLocation)) {
                    TAB_DESIGN_MAP.put(tabLocation, tabDesign);
                }
            }
        }
    }

    public static class TabDesign {
        private static final ResourceLocation DEFAULT_SPACE_FILLER = ModernTabs.path("filler/default_space_filler");

        public static final Codec<TabDesign> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.BOOL.optionalFieldOf("sectionsEnabled", false).forGetter(TabDesign::areSectionsEnabled),
                Codec.BOOL.optionalFieldOf("allowLessVisibleRows", true).forGetter(TabDesign::doesAllowLessVisibleRows),
                Codec.BOOL.optionalFieldOf("overwritesDefaultContent", false).forGetter(TabDesign::isOverwritingDefaultContent),
                SimpleColor.CODEC.optionalFieldOf("color").forGetter(nullable(TabDesign::getColor)),
                TabBackground.CODEC.optionalFieldOf("background").forGetter(nullable(TabDesign::getBackground)),
                TabButton.CODEC.optionalFieldOf("button").forGetter(nullable(TabDesign::getTabButton)),
                Searchbar.CODEC.optionalFieldOf("searchbar").forGetter(nullable(TabDesign::getSearchbar)),
                CustomTabTitle.CODEC.optionalFieldOf("title").forGetter(nullable(TabDesign::getCustomTabTitel)),
                ResourceLocation.CODEC.optionalFieldOf("fillerLocation").forGetter(nullable(TabDesign::getFillerLocation)),
                ResourceLocation.CODEC.optionalFieldOf("scrollerLocation").forGetter(nullable(TabDesign::getScrollerLocation)),
                ResourceLocation.CODEC.listOf().optionalFieldOf("sections", new ArrayList<>()).forGetter(TabDesign::getSections),
                Content.CODEC.optionalFieldOf("content").forGetter(nullable(TabDesign::getTabContent))
        ).apply(instance, TabDesign::new));

        private boolean sectionsEnabled = false;
        private boolean allowLessVisibleRows = true;
        private boolean overwritesDefaultContent = false;
        private SimpleColor color = null;
        private TabBackground background = null;
        private TabButton tabButton = null;
        private Searchbar searchbar = null;
        private CustomTabTitle<?> customTabTitel = null;
        private ResourceLocation fillerLocation = DEFAULT_SPACE_FILLER;
        private ResourceLocation scrollerLocation = null;
        private List<ResourceLocation> sections = new ArrayList<>();
        private Content tabContent = null;

        public TabDesign(boolean sectionsEnabled, boolean allowLessVisibleRows, boolean overwritesDefaultContent, @Nullable SimpleColor color, @Nullable TabBackground background, @Nullable TabButton tabButton, @Nullable Searchbar searchbar, @Nullable CustomTabTitle<?> customTabTitel , @Nullable ResourceLocation fillerLocation, @Nullable ResourceLocation tabScrollerLocation, List<ResourceLocation> sections, @Nullable Content tabContent) {
            this.sectionsEnabled = sectionsEnabled;
            this.allowLessVisibleRows = allowLessVisibleRows;
            this.overwritesDefaultContent = overwritesDefaultContent;
            this.color = color;
            this.background = background;
            this.tabButton = tabButton;
            this.searchbar = searchbar;
            this.customTabTitel = customTabTitel;
            this.fillerLocation = fillerLocation;
            this.scrollerLocation = tabScrollerLocation;
            this.sections = sections;
            this.tabContent = tabContent;
        }

        @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
        public TabDesign(boolean sectionsEnabled, boolean allowLessVisibleRows, boolean overwritesDefaultContent, Optional<SimpleColor> color, Optional<TabBackground> background, Optional<TabButton> tabButton, Optional<Searchbar> searchbar, Optional<CustomTabTitle<?>> customTabTitel , Optional<ResourceLocation> fillerLocation, Optional<ResourceLocation> tabScrollerLocation, List<ResourceLocation> sections, Optional<Content> tabContent) {
            this(sectionsEnabled, allowLessVisibleRows, overwritesDefaultContent, color.orElse(null), background.orElse(null), tabButton.orElse(null), searchbar.orElse(null), customTabTitel.orElse(null), fillerLocation.orElse(null), tabScrollerLocation.orElse(null), sections, tabContent.orElse(null));
        }

        public TabDesign() {}

        public TabDesign withSections() {
            this.sectionsEnabled = true;
            return this;
        }

        public TabDesign sectionsEnabled(boolean sectionsEnabled) {
            this.sectionsEnabled = sectionsEnabled;
            return this;
        }

        public TabDesign withLessVisibleRows() {
            this.allowLessVisibleRows = true;
            return this;
        }

        public TabDesign allowLessVisibleRows(boolean allowLessVisibleRows) {
            this.allowLessVisibleRows = allowLessVisibleRows;
            return this;
        }

        public TabDesign overwritesDefaultContent() {
            this.overwritesDefaultContent = true;
            return this;
        }

        public TabDesign overwritesDefaultContent(boolean overwritesDefaultContent) {
            this.overwritesDefaultContent = overwritesDefaultContent;
            return this;
        }

        public TabDesign searchbar(Searchbar searchbar) {
            this.searchbar = searchbar;
            return this;
        }

        public TabDesign withSearchbar() {
            this.searchbar = new Searchbar();
            return this;
        }

        public TabDesign tabButton(TabButton tabButton) {
            this.tabButton = tabButton;
            return this;
        }

        public TabDesign fillerLocation(ResourceLocation fillerLocation) {
            this.fillerLocation = fillerLocation;
            return this;
        }

        public TabDesign iconLocation(ResourceLocation tabIconLocation) {
            tabButton(Objects.requireNonNullElseGet(this.tabButton, TabButton::new));
            this.tabButton.icon(Objects.requireNonNullElseGet(this.tabButton.getIcon(), TabIcon::new).location(tabIconLocation));
            return this;
        }

        public TabDesign scrollerLocation(ResourceLocation tabScrollerLocation) {
            this.scrollerLocation = tabScrollerLocation;
            return this;
        }

        public TabDesign customTabTitel(CustomTabTitle<?> customTabTitel) {
            this.customTabTitel = customTabTitel;
            return this;
        }

        public TabDesign background(TabBackground background) {
            this.background = background;
            return this;
        }

        public TabDesign backgroundColor(SimpleColor backgroundColor) {
            return background(Objects.requireNonNullElseGet(this.background, TabBackground::new).color(backgroundColor));
        }

        public TabDesign color(SimpleColor color) {
            this.background = Objects.requireNonNullElseGet(this.background, TabBackground::new).color(color);
            this.color = color;
            return this;
        }

        public TabDesign sections(List<ResourceLocation> sections) {
            this.sections = sections;
            return this;
        }

        public TabDesign addSection(ResourceLocation section) {
            this.sections.add(section);
            return this;
        }

        public TabDesign removeSection(ResourceLocation section) {
            this.sections.remove(section);
            return this;
        }

        public TabDesign tabContent(Content tabContent) {
            this.tabContent = tabContent;
            return this;
        }

        public void apply(CreativeModeTab tab) {
            if(tab == null) {
                throw new NullPointerException(ModernTabs.MOD_NAME +  "ModernTabs - couldn't find tab in the registry!");
            }
            ResourceLocation tabLocation = BuiltInRegistries.CREATIVE_MODE_TAB.getKey(tab);
            CreativeModeTabExtension tabExtension = (CreativeModeTabExtension) tab;

            tabExtension.moderntabs$setSectionsEnabled(this.sectionsEnabled);
            tabExtension.moderntabs$setAllowLessVisibleRows(this.allowLessVisibleRows);
            tabExtension.moderntabs$setOverwritingDefaultContent(this.overwritesDefaultContent);

            tabExtension.moderntabs$setBackground(this.background);
            tabExtension.moderntabs$setCustomTabButton(this.tabButton != null ? this.tabButton.tabButtonSpritesLocation(tabLocation) : null);
            tabExtension.moderntabs$setCustomSearchbar(this.searchbar);
            tabExtension.moderntabs$setCustomTabTitel(this.customTabTitel);
            tabExtension.moderntabs$setFiller(this.fillerLocation);
            tabExtension.moderntabs$setCustomScroller(this.scrollerLocation);
            tabExtension.moderntabs$setSections(this.sections);
            tabExtension.moderntabs$setCustomTabContent(this.tabContent);
        }

        public boolean areSectionsEnabled() {
            return sectionsEnabled;
        }

        public boolean doesAllowLessVisibleRows() {
            return allowLessVisibleRows;
        }

        public boolean isOverwritingDefaultContent() {
            return overwritesDefaultContent;
        }

        public SimpleColor getColor() {
            return color;
        }

        public TabBackground getBackground() {
            return background;
        }

        public TabButton getTabButton() {
            return tabButton;
        }

        public Searchbar getSearchbar() {
            return searchbar;
        }

        public CustomTabTitle<?> getCustomTabTitel() {
            return customTabTitel;
        }

        public ResourceLocation getFillerLocation() {
            return fillerLocation;
        }

        public ResourceLocation getScrollerLocation() {
            return scrollerLocation;
        }

        public List<ResourceLocation> getSections() {
            return sections;
        }

        public Content getTabContent() {
            return tabContent;
        }

    }
}