package com.rebeyka.acapi.actionables;

import java.util.Collection;

import com.rebeyka.acapi.entities.BasePlayable;
import com.rebeyka.acapi.entities.PlayArea;

public class MoveCardActionable extends Actionable {

	private PlayArea<? extends Collection<?>, ?  extends BasePlayable> originPlayArea;
	
	private PlayArea<? extends Collection<?>, ? extends BasePlayable> targetPlayArea;
	
	public MoveCardActionable(String actionableId, PlayArea<? extends Collection<?>,? extends BasePlayable> originPlayArea, PlayArea<? extends Collection<?>,? extends BasePlayable> targetPlayArea) {
		super(actionableId);
		this.originPlayArea = originPlayArea;
		this.targetPlayArea = targetPlayArea;
	}

	@Override
	public ActionableReturn execute() {
		//TODO add generic types
		originPlayArea.getAll().removeAll(getParent().getTargets());
		targetPlayArea.addAll(getParent().getTargets());
		return ActionableReturn.empty();
	}

	@Override
	public void rollback() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getMessage() {
		return "moving %s from %s to %s".formatted(getParent().getTargets(),originPlayArea,targetPlayArea);
	}

}
