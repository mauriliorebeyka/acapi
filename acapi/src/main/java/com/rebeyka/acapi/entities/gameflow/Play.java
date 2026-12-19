package com.rebeyka.acapi.entities.gameflow;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.rebeyka.acapi.actionables.Actionable;
import com.rebeyka.acapi.check.Checkable;
import com.rebeyka.acapi.check.Checker;
import com.rebeyka.acapi.entities.Cost;
import com.rebeyka.acapi.entities.Game;
import com.rebeyka.acapi.entities.GameEntity;
import com.rebeyka.acapi.entities.Playable;
import com.rebeyka.acapi.entities.Player;

public class Play extends GameEntity {

	private Playable origin;

	private List<Playable> targets;

	private Cost cost;

	private Checkable<Player> enabledPlayers;

	private Checkable<Playable> condition;

	private List<Checkable<Playable>> validTarget;

	private List<Actionable> actionables;

	private Trigger triggeredBy;

	private List<String> follows;

	private boolean immediate;

	private Play(Builder builder) {
		super(builder.id);
		this.origin = builder.origin;
		this.targets = builder.targets;
		this.cost = builder.cost;
		this.enabledPlayers = builder.enablePlayers;
		this.condition = builder.condition;
		this.validTarget = builder.validTarget;
		this.actionables = builder.actionables;
		this.triggeredBy = builder.triggeredBy;
		this.follows = builder.follows;
		this.immediate = builder.immediate;
		setGame(builder.game);

	}

	public Playable getOrigin() {
		return origin;
	}

	public List<Playable> getTargets() {
		return targets;
	}

	public Cost getCost() {
		return cost;
	}

	public Checkable<Player> getEnabledPlayers() {
		return enabledPlayers;
	}

	public Checkable<Playable> getCondition() {
		return condition;
	}

	public List<Checkable<Playable>> getValidTarget() {
		return validTarget;
	}

	public List<Actionable> getActionables() {
		return actionables.stream().map(actionable -> actionable.copy(this)).collect(Collectors.toList());
	}

	public List<Actionable> getActionableTemplates() {
		return actionables;
	}

	public Trigger getTriggeredBy() {
		return triggeredBy;
	}

	public List<String> getFollows() {
		return follows;
	}

	public boolean isImmediate() {
		return immediate;
	}

	public boolean isEnabledToPlayer(Player player) {
		return getEnabledPlayers().check(player);
	}

	public boolean isPossible() {
		return getCondition().check(origin);
	}

	public boolean areTargetsValid() {
		if (validTarget.isEmpty()) {
			return getTargets().isEmpty();
		}
		for (int i = 0; i < getTargets().size(); i++) {
			Checkable<Playable> checker = validTarget.get( i >= validTarget.size() ? validTarget.size() - 1 : i);
			if (!checker.check(getTargets().get(i))) {
				return false;
			}
		}
		return true;
	}

	public Builder copy() {
		return new Builder(this);
	}

	public static class Builder {

		private String id;

		private Playable origin;

		private List<Playable> targets;

		private Game game;

		private Cost cost;

		private Checkable<Player> enablePlayers;

		private Checkable<Playable> condition;

		private List<Checkable<Playable>> validTarget;

		private List<Actionable> actionables;

		private Trigger triggeredBy;

		private List<String> follows;

		private boolean immediate;

		public Builder() {
			this.enablePlayers = Checker.always();
			this.condition = Checker.always();
			this.validTarget = List.of(Checker.always());
			this.actionables = new ArrayList<>();
			this.follows = new ArrayList<>();
		}

		public Builder(Play copy) {
			this.id = copy.getId();
			this.origin = copy.getOrigin();
			this.targets = copy.getTargets();
			this.cost = copy.getCost();
			this.enablePlayers = copy.getEnabledPlayers();
			this.condition = copy.getCondition();
			this.validTarget = copy.getValidTarget();
			this.actionables = copy.getActionableTemplates();
			this.follows = copy.getFollows();
			this.immediate = copy.isImmediate();

			this.game = copy.getGame();
		}

		public Builder id(String id) {
			this.id = id;
			return this;
		}

		public Builder origin(Playable origin) {
			this.origin = origin;
			return this;
		}

		public Builder targets(List<Playable> targets) {
			this.targets = targets;
			return this;
		}

		public Builder target(Playable target) {
			return targets(List.of(target));
		}

		public Builder game(Game game) {
			this.game = game;
			return this;
		}

		public Builder cost(Cost cost) {
			this.cost = cost;
			return this;
		}

		public Builder enabledForPlayers(Checkable<Player> enablePlayers) {
			this.enablePlayers = enablePlayers;
			return this;
		}

		public Builder condition(Checkable<Playable> condition) {
			this.condition = condition;
			return this;
		}

		public Builder validTargets(List<Checkable<Playable>> validTarget) {
			this.validTarget = validTarget;
			return this;
		}

		public Builder actionables(List<Actionable> actionables) {
			this.actionables = new ArrayList<Actionable>(actionables);
			return this;
		}

		public Builder actionables(Actionable... actionables) {
			this.actionables = Stream.of(actionables).toList();
			return this;
		}

		public Builder actionable(Actionable actionable) {
			return actionables(List.of(actionable));
		}

		public Builder triggeredBy(Trigger trigger) {
			this.triggeredBy = trigger;
			return this;
		}

		public Builder follows(List<String> playIds) {
			this.follows = new ArrayList<>(playIds);
			return this;
		}

		public Builder follows(String... playIds) {
			return follows(Stream.of(playIds).toList());
		}

		public Builder follows(String playId) {
			return follows(List.of(playId));
		}

		public Builder immediate(boolean immediate) {
			this.immediate = immediate;
			return this;
		}

		public Play build() {
			if (id == null) {
				throw new IllegalArgumentException("name cannot be null");
			}
			return new Play(this);
		}
	}
}
