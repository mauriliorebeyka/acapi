package com.rebeyka.acapi.entities;

import java.util.List;

import com.google.common.reflect.TypeParameter;
import com.google.common.reflect.TypeToken;
import com.rebeyka.acapi.actionables.Actionable;
import com.rebeyka.acapi.random.DiceSet;

public class Types {

	public static final <T> TypeToken<T> of(Class<T> clazz) {
		return TypeToken.of(clazz);
	}

	@SuppressWarnings("unchecked")
	public static final <T> TypeToken<T> of(T instance) {
		return TypeToken.of((Class<T>) instance.getClass());
	}

	public static final <T> TypeToken<DiceSet<T>> diceSetOf(TypeToken<T> typeToken) {
		return new TypeToken<DiceSet<T>>() {
			private static final long serialVersionUID = -2517161861049526012L;
		}.where(new TypeParameter<T>() {
		}, typeToken);
	}

	public static final <T> TypeToken<List<T>> listOf(TypeToken<T> typeToken) {
		return new TypeToken<List<T>>() {
			private static final long serialVersionUID = -2517161861049526012L;
		}.where(new TypeParameter<T>() {
		}, typeToken);
	}

	public static final <T> TypeToken<DiceSet<T>> diceSetOf(Class<T> clazz) {
		return diceSetOf(TypeToken.of(clazz));
	}

	public static final <T> TypeToken<List<T>> listOf(Class<T> clazz) {
		return listOf(TypeToken.of(clazz));
	}
	
	@SuppressWarnings("unchecked")
	public static final <T> TypeToken<DiceSet<T>> diceSetOf(DiceSet<T> base) {
		T value = base.getValues().getFirst();
		Class<T> clazz = (Class<T>) value.getClass();
		return diceSetOf(clazz);
	}

	public static final TypeToken<Integer> integer() {
		return TypeToken.of(Integer.class);
	}

	public static final TypeToken<Integer> INT = integer();

	public static TypeToken<String> string() {
		return TypeToken.of(String.class);
	}

	public static final TypeToken<String> STRING = string();

	public static final TypeToken<Boolean> bool() {
		return TypeToken.of(Boolean.class);
	}

	public static final TypeToken<Boolean> BOOLEAN = bool();
	
	public static final TypeToken<Playable> playable() {
		return TypeToken.of(Playable.class);
	}
	
	public static final TypeToken<Playable> PLAYABLE = playable();
	
	public static final TypeToken<Actionable> actionable() {
		return TypeToken.of(Actionable.class); 
	}
	
	public static final TypeToken<Actionable> ACTIONABLE = actionable();
}
