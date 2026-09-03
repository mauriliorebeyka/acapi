package com.rebeyka.acapi.actionables.gameflow;

import com.rebeyka.acapi.actionables.Actionable;
import com.rebeyka.acapi.actionables.ActionableReturn;
import com.rebeyka.acapi.entities.Types;

public class EndTurnActionable extends Actionable {

	public static final String ID = "EndTurn";
	
	public EndTurnActionable() {
		this(true);
	}

	public EndTurnActionable(boolean pass) {
		super(ID);
	}

	@Override
	public ActionableReturn execute() {
		getParent().getGame().getGameFlow().nextTurn();
		//TODO Setting this variable here doesn't look a good idea, maybe find a better way to get the turn flow going
		getParent().getOrigin().getAttribute("PASSED_TURN",Types.BOOLEAN).setValue(true);
		return ActionableReturn.empty();
	}

	@Override
	public void rollback() {
		// TODO Auto-generated method stub

	}

	@Override
	public String getMessage() {
		return "%s ended their turn, active player is now %s. Currently on round %s".formatted(getParent().getOrigin(),
				getParent().getOrigin().getGame().getGameFlow().getActivePlayers(),
				getParent().getOrigin().getGame().getGameFlow().getRound());
	}

}
