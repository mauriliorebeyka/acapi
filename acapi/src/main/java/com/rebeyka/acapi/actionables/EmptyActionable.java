package com.rebeyka.acapi.actionables;

public class EmptyActionable extends Actionable{

	public EmptyActionable() {
		super("EMPTY");
	}

	@Override
	public ActionableReturn execute() {
		return ActionableReturn.empty();
	}

	@Override
	public void rollback() {
		
	}

	@Override
	public String getMessage() {
		return "empty";
	}

}
