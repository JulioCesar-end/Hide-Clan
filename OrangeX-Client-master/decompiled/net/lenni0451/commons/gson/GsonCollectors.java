package net.lenni0451.commons.gson;

import java.util.function.Function;
import java.util.stream.Collector;
import net.lenni0451.commons.gson.elements.GsonArray;
import net.lenni0451.commons.gson.elements.GsonElement;
import net.lenni0451.commons.gson.elements.GsonObject;

public class GsonCollectors {
    public static <T extends GsonElement> Collector<T, ?, GsonArray> toArray() {
        return Collector.of(GsonArray::new, GsonArray::add, (elements, other) -> {
            if (elements.isEmpty()) {
                return other;
            }
            if (other.isEmpty()) {
                return elements;
            }
            GsonArray result = new GsonArray();
            result.addAll((GsonArray)elements);
            result.addAll((GsonArray)other);
            return result;
        }, new Collector.Characteristics[0]);
    }

    public static <P, V extends GsonElement> Collector<P, ?, GsonObject> toObject(Function<P, String> keyMapper, Function<P, V> valueMapper) {
        return Collector.of(GsonObject::new, (entries, p) -> entries.add((String)keyMapper.apply(p), (GsonElement)valueMapper.apply(p)), (entries, entries2) -> {
            if (entries.isEmpty()) {
                return entries2;
            }
            if (entries2.isEmpty()) {
                return entries;
            }
            GsonObject result = new GsonObject();
            result.addAll((GsonObject)entries);
            result.addAll((GsonObject)entries2);
            return result;
        }, new Collector.Characteristics[0]);
    }
}
