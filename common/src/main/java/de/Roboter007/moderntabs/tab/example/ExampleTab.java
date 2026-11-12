package de.Roboter007.moderntabs.tab.example;

import de.Roboter007.moderntabs.ModernTabs;
import de.Roboter007.moderntabs.color.ColorPresets;
import de.Roboter007.moderntabs.color.SimpleColor;
import de.Roboter007.moderntabs.platform.ModernTabsPlatform;
import de.Roboter007.moderntabs.tab.content.TabContent;
import de.Roboter007.moderntabs.tab.searchbar.Searchbar;
import de.Roboter007.moderntabs.tab.section.Section;
import de.Roboter007.moderntabs.tab.section.states.ElementOrientation;
import de.Roboter007.moderntabs.tab.title.CustomTabTitle;
import de.Roboter007.moderntabs.tab.title.SpriteTabTitle;
import de.Roboter007.moderntabs.util.SectionUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.List;

public final class ExampleTab {

    public static final ResourceLocation TAB_ID = ModernTabs.path("example");

    private static final ResourceLocation SECTION_BUILDING_BLOCKS = ModernTabs.path("example_building_blocks");
    private static final ResourceLocation SECTION_TOOLS_AND_WEAPONS = ModernTabs.path("example_tools_and_weapons");
    private static final ResourceLocation SECTION_FOOD = ModernTabs.path("example_food");

    public static final List<Item> BUILDING_BLOCKS = List.of(
            Items.DIRT, Items.GRASS_BLOCK, Items.STONE, Items.COBBLESTONE,
            Items.OAK_LOG, Items.OAK_PLANKS, Items.GLASS, Items.BRICKS,
            Items.SAND, Items.SANDSTONE, Items.TERRACOTTA
    );

    public static final List<Item> TOOLS_AND_WEAPONS = List.of(
            Items.DIAMOND_SWORD, Items.DIAMOND_PICKAXE, Items.DIAMOND_AXE, Items.DIAMOND_SHOVEL,
            Items.DIAMOND_HOE, Items.BOW, Items.CROSSBOW, Items.ARROW,
            Items.SHIELD, Items.TRIDENT, Items.FISHING_ROD
    );

    public static final List<Item> FOOD = List.of(
            Items.APPLE, Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE, Items.BREAD,
            Items.COOKED_BEEF, Items.COOKED_PORKCHOP, Items.CAKE, Items.COOKIE,
            Items.CARROT, Items.GOLDEN_CARROT, Items.MELON_SLICE, Items.PUMPKIN_PIE
    );

    public static final CreativeModeTab TAB = ModernTabsPlatform.get().creativeBuilder()
            .title(Component.translatable("moderntabs.creativeTab.example"))
            .displayItems((parameters, output) -> {
                BUILDING_BLOCKS.forEach(output::accept);
                TOOLS_AND_WEAPONS.forEach(output::accept);
                FOOD.forEach(output::accept);
            })
            .build();


    private ExampleTab() {
    }

    public static void init() {
        SimpleColor example_color = ColorPresets.CHARCOAL;
        SpriteTabTitle spriteTabTitel = new SpriteTabTitle()
                .backgroundColor(new SimpleColor("#00C8B8").toComplex().darken(0.4f))
                .textOrientation(ElementOrientation.LEFT)
                .spriteTitelLocation(ModernTabs.path("container/creative_inventory/titel"))
                .width(64)
                .height(10);

        Searchbar searchbar = new Searchbar().orientation(ElementOrientation.RIGHT);

        /*AuraTabTitle auraTabTitel = (AuraTabTitle) new AuraTabTitle()
                .color2(new ComplexColor("#36454F").darken(0.4f))
                .color(new ComplexColor("#36454F"))
                .textOrientation(ElementOrientation.RIGHT)
                .backgroundColor(new ComplexColor("#36454F").darken(0.75f)); */

        TabContent content = new TabContent()
                .addSection(SECTION_BUILDING_BLOCKS)
                .addSection(SECTION_TOOLS_AND_WEAPONS)
                .addSection(SECTION_FOOD)
                .addSection(ModernTabs.path("test"));

        Section test = new Section()
                .addContent(Items.ACACIA_BOAT.getDefaultInstance())
                        .title(new CustomTabTitle<>().color(ColorPresets.AQUAMARINE));

        SectionUtil.register(ModernTabs.path("test"), test);

        /*SectionUtil.addItemList(SECTION_BUILDING_BLOCKS, BUILDING_BLOCKS);
        SectionUtil.addItemList(SECTION_TOOLS_AND_WEAPONS, TOOLS_AND_WEAPONS);
        SectionUtil.addItemList(SECTION_FOOD, FOOD); */

        ModernTabs.TabDesign tabDesign = new ModernTabs.TabDesign()
                .withSections()
                .searchbar(searchbar)
                .iconLocation(ModernTabs.path("container/creative_inventory/icon"))
                .tabContent(content)
                //.tabButton(tabButton)
                .color(example_color)
                .customTabTitel(spriteTabTitel);

        ModernTabs.configureTab(TAB, tabDesign);
    }
}
