package de.Roboter007.moderntabs.tab.section;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.tab.section.decoration.Banner;
import de.Roboter007.moderntabs.tab.section.decoration.Overlay;
import de.Roboter007.moderntabs.tab.section.toggle.SectionToggle;
import de.Roboter007.moderntabs.tab.title.CustomTabTitle;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static de.Roboter007.moderntabs.util.CodecUtil.nullable;

public class Section {

    public static final Codec<Section> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ItemStack.CODEC.listOf().optionalFieldOf("content", new ArrayList<>()).forGetter(Section::getContent),
            CustomTabTitle.CODEC.fieldOf("title").forGetter(Section::getTitle),
            Banner.CODEC.fieldOf("banner").forGetter(Section::getBanner),
            Overlay.CODEC.optionalFieldOf("overlay").forGetter(nullable(Section::getOverlay)),
            SectionToggle.CODEC.optionalFieldOf("sectionToggle").forGetter(nullable(Section::getSectionToggle))
    ).apply(instance, Section::codec));

    private List<ItemStack> content = new ArrayList<>();
    private CustomTabTitle<?> title = null;
    private Banner banner = null;
    private Overlay overlay = null;
    private SectionToggle sectionToggle = null;

    public Section(List<ItemStack> content, CustomTabTitle<?> title, Banner banner, Overlay overlay, SectionToggle sectionToggle) {
        this.content = content;
        this.title = title;
        this.banner = banner;
        this.overlay = overlay;
        this.sectionToggle = sectionToggle;
    }

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    public static Section codec(List<ItemStack> content, CustomTabTitle<?> title, Banner banner, Optional<Overlay> overlay, Optional<SectionToggle> sectionToggle) {
        return new Section(content, title, banner, overlay.orElse(null), sectionToggle.orElse(null));
    }

    public Section() {}

    public Section content(List<ItemStack> content) {
        this.content = content;
        return this;
    }

    public Section addContent(ItemStack itemStack) {
        this.content.add(itemStack);
        return this;
    }

    public Section title(CustomTabTitle<?> title) {
        this.title = title;
        return this;
    }

    public Section banner(Banner banner) {
        this.banner = banner;
        return this;
    }

    public Section overlay(Overlay overlay) {
        this.overlay = overlay;
        return this;
    }

    public Section sectionToggle(SectionToggle sectionToggle) {
        this.sectionToggle = sectionToggle;
        return this;
    }


    public List<ItemStack> getContent() {
        return content;
    }

    public CustomTabTitle<?> getTitle() {
        return title;
    }

    public Banner getBanner() {
        return banner;
    }

    public Overlay getOverlay() {
        return overlay;
    }

    public SectionToggle getSectionToggle() {
        return sectionToggle;
    }
}
