package com.rebeyka.acapi.actionables;

import com.google.common.reflect.TypeToken;

public class ActionableReturn {
	
	private final Object value;
	private final TypeToken<?> type;
	
	private ActionableReturn(Object value, TypeToken<?> type) {
		this.value = value;
		this.type = type;
	}
	
	public static ActionableReturn empty() {
		return new ActionableReturn(null, null);
	}
	
	public static <T> ActionableReturn of(T value) {
		if (value == null) {
			return empty();
		}
		@SuppressWarnings("unchecked")
		Class<T> clazz = (Class<T>) value.getClass();
		return new ActionableReturn(value, TypeToken.of(clazz));
	}
	
	public static <T> ActionableReturn of(T value, TypeToken<T> type) {
		if (value == null) {
			return empty();
		}
		return new ActionableReturn(value, type);
	}
	
	public boolean isEmpty() {
		return value == null;
	}
	
	public <T> T getValue(Class<T> expectedType) {
		return getValue(TypeToken.of(expectedType));
	}
	
	@SuppressWarnings("unchecked")
	public <T> T getValue(TypeToken<T> expectedType) {
		if (isEmpty()) {
			throw new IllegalStateException("Cannot get value from empty ActionableReturn");
		}
		Class<?> rawType = expectedType.getRawType();
		if (!rawType.isInstance(value)) {
			throw new ClassCastException(
				String.format("Expected type %s but ActionableReturn contains %s", 
					expectedType.getType().getTypeName(), 
					value.getClass().getName())
			);
		}
		return (T) value;
	}
	
	public TypeToken<?> getType() {
		return type;
	}
	
	public Object getRawValue() {
		return value;
	}
}
