package de.Roboter007.moderntabs.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.joml.Vector2i;

import java.util.Optional;
import java.util.function.Function;

public class CodecUtil {

    public static final Codec<Vector2i> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("x").forGetter(vec -> vec.x),
            Codec.INT.fieldOf("y").forGetter(vec -> vec.y)
    ).apply(instance, Vector2i::new));

    public static <T, R> Function<T, Optional<R>> nullable(Function<T, R> getter) {
        return getter.andThen(Optional::ofNullable);
    }

    public static final Codec<TagKey<Item>> ITEM_TAG_CODEC = Codec.STRING.comapFlatMap(CodecUtil::parseItemTag, tag -> "#" + tag.location());

    private static DataResult<TagKey<Item>> parseItemTag(String value) {
        String id = value.startsWith("#") ? value.substring(1) : value;
        ResourceLocation location = ResourceLocation.tryParse(id);
        if (location == null) {
            return DataResult.error(() -> "Invalid item tag id '" + value + "'");
        }
        return DataResult.success(TagKey.create(Registries.ITEM, location));
    }
}
