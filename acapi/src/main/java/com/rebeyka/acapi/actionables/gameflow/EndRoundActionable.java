package com.rebeyka.acapi.actionables.gameflow;

import com.rebeyka.acapi.actionables.Actionable;
import com.rebeyka.acapi.actionables.ActionableReturn;

public class EndRoundActionable extends Actionable{

	public static final String ID = "EndRound";
	
	public EndRoundActionable() {
		super(ID);
	}

	@Override
	public ActionableReturn execute() {
		getParent().getGame().getGameFlow().nextRound();
		return ActionableReturn.empty();
	}

	@Override
	public void rollback() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getMessage() {
		return "Ending round";
	}


}
