package io.zershyan.customattributes.registry.attachment;

import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

/**
 * 玩家自己设定的目标最终值：属性ID → 目标值。
 * <p>自己持有一份可变 Map：{@code Codec.unboundedMap} 解码出来的是不可变集合，
 * 直接在上面增删会抛 {@link UnsupportedOperationException}。</p>
 */
public class AttributeTargets {
    public static final Codec<AttributeTargets> CODEC = Codec.unboundedMap(ResourceLocation.CODEC, Codec.DOUBLE)
            .xmap(AttributeTargets::new, AttributeTargets::asMap);

    private final Map<ResourceLocation, Double> values = new HashMap<>();

    public AttributeTargets() {
    }

    private AttributeTargets(Map<ResourceLocation, Double> decoded) {
        this.values.putAll(decoded);
    }

    private Map<ResourceLocation, Double> asMap() {
        return values;
    }

    public Double get(ResourceLocation id) {
        return values.get(id);
    }

    public void put(ResourceLocation id, double value) {
        values.put(id, value);
    }

    public void remove(ResourceLocation id) {
        values.remove(id);
    }

    public boolean containsKey(ResourceLocation id) {
        return values.containsKey(id);
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    public void removeIf(Predicate<ResourceLocation> predicate) {
        values.keySet().removeIf(predicate);
    }
}
