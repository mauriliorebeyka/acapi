package com.rebeyka.acapi.entities;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.rebeyka.acapi.actionables.Actionable;
import com.rebeyka.acapi.builders.PlayFactory;
import com.rebeyka.acapi.entities.gameflow.Play;
import com.rebeyka.acapi.entities.gameflow.Ranking;
import com.rebeyka.acapi.entities.gameflow.Timeline;
import com.rebeyka.acapi.entities.gameflow.Trigger;
import com.rebeyka.acapi.exceptions.GameElementNotFoundException;

public class GameTest {

	@Mock
	private Player mockPlayer;

	@Mock
	private Player mockOpponent;

	@Mock
	private Timeline mockTimeline;

	@Mock
	private PlayFactory mockPlayFactory;

	private Game game;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.openMocks(this);

		game = new Game("TEST", List.of(mockPlayer, mockOpponent));
		game.setTimeline(mockTimeline);
		game.setPlayFactory(mockPlayFactory);

		when(mockPlayer.getGame()).thenReturn(game);
		when(mockOpponent.getGame()).thenReturn(game);

	}

	@Test
	public void testDeclarePlay() {
		Play play = mock(Play.class);
		when(play.isPossible()).thenReturn(true);
		when(play.isEnabledToPlayer(mockPlayer)).thenReturn(true);
		when(play.areTargetsValid()).thenReturn(true);
		when(play.isImmediate()).thenReturn(true);
		when(mockPlayFactory.copyOf(play, List.of(mockPlayer))).thenReturn(play);
		when(mockTimeline.hasNext()).thenReturn(false);

		assertThat(game.declarePlay(mockPlayer, play, mockPlayer)).isTrue();
		verify(mockTimeline).hasNext();
		verify(mockTimeline).queue(play);
		verify(mockTimeline,times(2)).getLogMessages();
		verify(play).isEnabledToPlayer(mockPlayer);
		verify(play).isPossible();
		verify(play).areTargetsValid();
		verify(play).getOrigin();
		verify(play).getId();
		verify(play).isImmediate();
		verifyNoMoreInteractions(mockTimeline);
		verifyNoMoreInteractions(play);
	}

	@Test
	public void testPlayNotPossible() {
		Play play = mock(Play.class);
		when(play.isPossible()).thenReturn(false);
		when(play.isEnabledToPlayer(mockPlayer)).thenReturn(true);
		when(mockPlayFactory.copyOf(play, List.of(mockPlayer))).thenReturn(play);
		when(mockTimeline.hasNext()).thenReturn(false);

		assertThat(game.declarePlay(mockPlayer, play, mockPlayer)).isFalse();
		verify(mockTimeline).hasNext();
		verify(mockTimeline,times(2)).getLogMessages();
		verify(play).getOrigin();
		verify(play).isEnabledToPlayer(mockPlayer);
		verify(play).getId();
		verify(play).isPossible();
		verify(play).isImmediate();
		verifyNoMoreInteractions(mockTimeline);
		verifyNoMoreInteractions(play);
	}

	@Test
	public void testPlaySkipQueue() {
		Play play = mock(Play.class);
		when(play.isPossible()).thenReturn(true);
		when(play.areTargetsValid()).thenReturn(true);
		when(play.isEnabledToPlayer(mockPlayer)).thenReturn(true);
		when(play.isImmediate()).thenReturn(true);
		when(mockPlayFactory.copyOf(play, List.of(mockPlayer))).thenReturn(play);
		when(mockTimeline.hasNext()).thenReturn(true);

		assertThat(game.declarePlay(mockPlayer, play, List.of(mockPlayer))).isTrue();
		verify(mockTimeline).hasNext();
		verify(mockTimeline).queue(play);
		verify(mockTimeline,times(2)).getLogMessages();
		verify(play).isEnabledToPlayer(mockPlayer);
		verify(play).isPossible();
		verify(play).areTargetsValid();
		verify(play).getOrigin();
		verify(play).getId();
		verify(play,times(2)).isImmediate();
		verifyNoMoreInteractions(mockTimeline);
		verifyNoMoreInteractions(play);
	}

	@Test
	public void testExecuteNextTimelineFail() {
		when(mockTimeline.executeNext()).thenReturn(false);

		assertThat(game.executeNext()).isFalse();
		verify(mockTimeline).executeNext();
		verifyNoMoreInteractions(mockTimeline);
	}

	@Test
	public void testExecuteAll() {
		when(mockTimeline.executeNext()).thenReturn(true, false);
		assertThat(game.executeAll()).isTrue();
		verify(mockTimeline, times(2)).executeNext();
		verifyNoMoreInteractions(mockTimeline);
	}

	@Test
	public void testExecuteAllNoExecutions() {
		when(mockTimeline.executeNext()).thenReturn(false);
		assertThat(game.executeAll()).isFalse();
		verify(mockTimeline).executeNext();
		verifyNoMoreInteractions(mockTimeline);
	}

	@Test
	public void testBeforeTriggersFollowPriority() {
		Actionable actionable = mock(Actionable.class);
		Trigger lateTrigger = mock(Trigger.class);
		when(lateTrigger.test(actionable)).thenReturn(true);
		Trigger earlyTrigger = mock(Trigger.class);
		when(earlyTrigger.test(actionable)).thenReturn(true);
		Trigger anotherEarlyTrigger = mock(Trigger.class);

		Play earlyPlay = mock(Play.class);
		Play latePlay = mock(Play.class);
		when(mockPlayFactory.fromTrigger(null, earlyTrigger)).thenReturn(earlyPlay);
		when(mockPlayFactory.fromTrigger(null, lateTrigger)).thenReturn(latePlay);

		game.registerBeforeTrigger(10, lateTrigger);
		game.registerBeforeTrigger(earlyTrigger);
		game.registerBeforeTrigger(anotherEarlyTrigger);
		assertThat(game.getBeforeTriggerActionables(actionable)).hasSize(2).containsExactly(earlyPlay, latePlay);
		verify(earlyTrigger).test(actionable);
		verify(anotherEarlyTrigger).test(actionable);
		verify(lateTrigger).test(actionable);
		verifyNoMoreInteractions(earlyTrigger, anotherEarlyTrigger, lateTrigger);
	}

	@Test
	public void testBeforeTriggerUniquelyAdded() {
		Trigger trigger = mock(Trigger.class);
		game.registerBeforeTrigger(trigger);
		game.registerBeforeTrigger(trigger);
		game.unregisterBeforeTrigger(trigger);
		assertThat(game.getBeforeTriggerActionables(null)).isEmpty();
		verifyNoInteractions(trigger);
	}

	@Test
	public void testBeforeTriggerRemoveInvalid() {
		assertThatThrownBy(() -> game.unregisterBeforeTrigger(null))
				.isExactlyInstanceOf(GameElementNotFoundException.class);
	}

	@Test
	public void testAfterTriggersFollowPriority() {
		Actionable actionable = mock(Actionable.class);
		Trigger lateTrigger = mock(Trigger.class);
		when(lateTrigger.test(actionable)).thenReturn(true);
		Trigger earlyTrigger = mock(Trigger.class);
		when(earlyTrigger.test(actionable)).thenReturn(true);
		Trigger anotherEarlyTrigger = mock(Trigger.class);

		Play earlyPlay = mock(Play.class);
		Play latePlay = mock(Play.class);
		when(mockPlayFactory.fromTrigger(null, earlyTrigger)).thenReturn(earlyPlay);
		when(mockPlayFactory.fromTrigger(null, lateTrigger)).thenReturn(latePlay);

		game.registerAfterTrigger(10, lateTrigger);
		game.registerAfterTrigger(earlyTrigger);
		game.registerAfterTrigger(anotherEarlyTrigger);
		assertThat(game.getAfterTriggerActionables(actionable)).hasSize(2).containsExactly(earlyPlay, latePlay);
		verify(earlyTrigger).test(actionable);
		verify(anotherEarlyTrigger).test(actionable);
		verify(lateTrigger).test(actionable);
		verifyNoMoreInteractions(earlyTrigger, anotherEarlyTrigger, lateTrigger);
	}

	@Test
	public void testAfterTriggerUniquelyAdded() {
		Trigger trigger = mock(Trigger.class);
		game.registerAfterTrigger(trigger);
		game.registerAfterTrigger(trigger);
		game.unregisterAfterTrigger(trigger);
		assertThat(game.getAfterTriggerActionables(null)).isEmpty();
		verifyNoInteractions(trigger);
	}

	@Test
	public void testAfterTriggerRemoveInvalid() {
		assertThatThrownBy(() -> game.unregisterAfterTrigger(null))
				.isExactlyInstanceOf(GameElementNotFoundException.class);
	}
}
