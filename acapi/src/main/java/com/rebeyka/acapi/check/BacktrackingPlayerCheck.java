package com.rebeyka.acapi.check;

import java.util.function.Function;

import com.rebeyka.acapi.entities.Player;

public class BacktrackingPlayerCheck<BASE, ROOT extends Checkable<BASE> & RootChecker<BASE, ROOT>>
		extends BacktrackingPlayableCheck<BASE,ROOT> {

	public BacktrackingPlayerCheck(Checkable<BASE> root, Function<BASE, Player> function) {
		super(root, f -> function.apply(f));
	}

	public ROOT isCurrentPlayer() {
		return addTest(p -> p.getGame().getGameFlow().isCurrentPlayer((Player)p), "is", "current player");
	}

	public ROOT isActivePlayer() {
		return addTest(p -> p.getGame().getGameFlow().isPlayerActive((Player)p), "is", "active player");
	}

}
