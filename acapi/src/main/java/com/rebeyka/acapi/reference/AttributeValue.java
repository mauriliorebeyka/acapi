package com.rebeyka.acapi.reference;

import java.util.function.Function;

import com.google.common.reflect.TypeToken;
import com.rebeyka.acapi.entities.Attribute;

public class AttributeValue<T extends Comparable<? super T>> {

    private String attributeName;

    private TypeToken<T> typeToken;

    private Function<Attribute<T>, T> valueFunction;

    private boolean raw;

    public AttributeValue(String attributeName, TypeToken<T> typeToken) {
        this.attributeName = attributeName;
        this.typeToken = typeToken;
        this.valueFunction = Attribute::getValue;
        raw = false;
    }

    public Value<T> getValue() {
        return playable -> valueFunction.apply(raw ? playable.getRawAttribute(attributeName, typeToken)
                : playable.getAttribute(attributeName, typeToken));
    }

    public AttributeValue<T> raw() {
        AttributeValue<T> newValue = new AttributeValue<>(attributeName, typeToken);
        newValue.raw = true;
        return newValue;
    }

    public Value<T> get() {
        this.valueFunction = Attribute::getValue;
        return getValue();
    }

    public Value<T> min() {
        this.valueFunction = Attribute::getMinValue;
        return getValue();
    }

    public Value<T> max() {
        this.valueFunction = Attribute::getMaxValue;
        return getValue();
    }

    public Value<T> initial() {
        this.valueFunction = Attribute::getInitialValue;
        return getValue();
    }

}
