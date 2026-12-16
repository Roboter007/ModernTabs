package de.Roboter007.moderntabs.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.Roboter007.moderntabs.tab.content.Content;
import de.Roboter007.moderntabs.tab.section.states.ElementOrientation;
import de.Roboter007.moderntabs.tab.title.CustomTabTitle;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import org.joml.Vector2i;

import java.util.HashMap;
import java.util.Optional;
import java.util.function.Function;

public class CodecUtil {

    public static final Codec<Vector2i> VECTOR2I_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("x").forGetter(vec -> vec.x),
            Codec.INT.fieldOf("y").forGetter(vec -> vec.y)
    ).apply(instance, Vector2i::new));

    public static final Codec<TagKey<Item>> ITEM_TAG_CODEC = Codec.STRING.comapFlatMap(CodecUtil::parseItemTag, tag -> "#" + tag.location());

    private static DataResult<TagKey<Item>> parseItemTag(String value) {
        String id = value.startsWith("#") ? value.substring(1) : value;
        ResourceLocation location = ResourceLocation.tryParse(id);
        if (location == null) {
            return DataResult.error(() -> "Invalid item tag id '" + value + "'");
        }
        return DataResult.success(TagKey.create(Registries.ITEM, location));
    }

    public static final Codec<HashMap<ResourceLocation, Content.ItemVisibility>> ITEM_VISIBILITY_MAP_CODEC =
            Codec.unboundedMap(ResourceLocation.CODEC, StringRepresentable.fromEnum(Content.ItemVisibility::values)).xmap(HashMap::new, map -> map);

    public static <T, R> Function<T, Optional<R>> nullable(Function<T, R> getter) {
        return getter.andThen(Optional::ofNullable);
    }
}
