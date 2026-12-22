package com.rebeyka.acapi.actionables;

import com.rebeyka.acapi.check.Checkable;
import com.rebeyka.acapi.entities.GameEntity;
import com.rebeyka.acapi.entities.Playable;
import com.rebeyka.acapi.entities.gameflow.Play;
import com.rebeyka.acapi.exceptions.ActionableCopyException;
import com.rebeyka.acapi.reference.Target;

public abstract class Actionable extends GameEntity implements Cloneable {

	private Play parent;

	protected Target target;

	public Actionable(String id) {
		super(id);
		target = Target.origin();
	}

	public abstract ActionableReturn execute();

	public abstract void rollback();

	public abstract String getMessage();

	public Actionable onTarget(Target target) {
		this.target = target;
		return this;
	}

	public Play getParent() {
		return parent;
	}

	public boolean check(Checkable<Actionable> condition) {
		return condition.check(this);
	}
	
	protected Actionable doClone() throws CloneNotSupportedException {
		return (Actionable)this.clone();
	}
	
	protected Playable getTarget() {
		return target.getTarget(getParent());
	}

	public Actionable copy(Play newParent) {
		try {
			Actionable copy = (Actionable) doClone();
			copy.parent = newParent;
			copy.setGame(copy.parent.getGame());
			return copy;
		} catch (CloneNotSupportedException e) {
			throw new ActionableCopyException(e);
		}
	}
	
}
