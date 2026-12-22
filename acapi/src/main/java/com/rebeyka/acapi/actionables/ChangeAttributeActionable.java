package com.rebeyka.acapi.actionables;

import java.util.function.BiFunction;

import com.rebeyka.acapi.entities.Attribute;
import com.rebeyka.acapi.entities.Playable;
import com.rebeyka.acapi.entities.Types;
import com.rebeyka.acapi.reference.Value;

public class ChangeAttributeActionable<T extends Comparable<? super T>> extends Actionable {

	String attributeName;

	private Value<T> value;

	private T originalValue;

	private Attribute<T> attribute;

	public ChangeAttributeActionable(String actionableId, String attributeName, Value<T> value) {
		super(actionableId);
		this.attributeName = attributeName;
		this.value = value;
	}

	@Override
	public ActionableReturn execute() {
		T newValue = value.getValue(getTarget());
		attribute = getTarget().getAttribute(attributeName, Types.of(newValue));
		originalValue = attribute.getValue();
		attribute.setValue(newValue);

		return ActionableReturn.empty();
	}

	@Override
	public void rollback() {
		attribute.setValue(originalValue);
	}

	@Override
	public String getMessage() {
		return "Changing attribute %s on %s to %s".formatted(attribute.getName(), getParent().getOrigin(),
				attribute.getValue());
	}
	
}
