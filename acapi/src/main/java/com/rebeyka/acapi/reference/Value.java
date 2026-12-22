package com.rebeyka.acapi.reference;

import com.google.common.reflect.TypeToken;
import com.rebeyka.acapi.entities.Playable;

@FunctionalInterface
public interface Value<T extends Comparable<? super T>> {

    T getValue(Playable playable);

    public static <T extends Comparable<? super T>> Value<T> value(T value) {
        return _ -> value;
    }

    public static <T extends Comparable<? super T>> Value<T> stack(TypeToken<T> typeToken) {
        return playable -> playable.getGame().getExecutionStack().pop(typeToken);
    }

    public static <T extends Comparable<? super T>> AttributeValue<T> attribute(String attributeName, TypeToken<T> typeToken) {
        return new AttributeValue<>(attributeName, typeToken);
    }
}
