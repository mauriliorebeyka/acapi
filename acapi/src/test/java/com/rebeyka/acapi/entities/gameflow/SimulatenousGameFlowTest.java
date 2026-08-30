package com.rebeyka.acapi.entities.gameflow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
import static org.mockito.MockitoAnnotations.openMocks;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import com.rebeyka.acapi.builders.GameFlowBuilder;
import com.rebeyka.acapi.check.Checker;
import com.rebeyka.acapi.entities.Game;
import com.rebeyka.acapi.entities.Player;

public class SimulatenousGameFlowTest {

	@Mock
	private Game game;

	@Mock
	private Player player1;

	@Mock
	private Player player2;

	@Mock
	private Player player3;

	private List<Player> players;

	private SimultaneousGameFlow playerOrder;

	private GameFlowBuilder builder;

	@BeforeEach
	public void setup() {
		openMocks(this);

		players = Arrays.asList(player1, player2, player3);
		when(game.getPlayers()).thenReturn(players);

		builder = new GameFlowBuilder(game)
				.withFirstPlayerPolicy(new NextPlayerFirstPlayerPolicy());
	}

	@Test
	public void testEndTurn() {
		playerOrder = new SimultaneousGameFlow(builder.withStaggerNewRound(false).withPassingCondition(Checker.whenPlayer().id().contains("PASSED")));
		when(player1.getId()).thenReturn("");
		when(player2.getId()).thenReturn("");
		when(player3.getId()).thenReturn("");
		assertThat(playerOrder.getCurrentPlayer()).isEqualTo(player1);
		assertThat(playerOrder.isPlayerActive(player1)).isTrue();
		assertThat(playerOrder.isPlayerActive(player2)).isTrue();
		assertThat(playerOrder.isPlayerActive(player3)).isTrue();
		when(player1.getId()).thenReturn("PASSED 1");
		when(player2.getId()).thenReturn("PASSED 2");
		assertThat(playerOrder.isPlayerActive(player1)).isFalse();
		assertThat(playerOrder.isPlayerActive(player2)).isFalse();
		assertThat(playerOrder.isPlayerActive(player3)).isTrue();
		when(player3.getId()).thenReturn("PASSED 3");
		playerOrder.nextRound();
		when(player1.getId()).thenReturn("");
		when(player2.getId()).thenReturn("");
		when(player3.getId()).thenReturn("");
		assertThat(playerOrder.getRound()).isEqualTo(2);
		assertThat(playerOrder.isPlayerActive(player1)).isTrue();
		assertThat(playerOrder.isPlayerActive(player2)).isTrue();
		assertThat(playerOrder.isPlayerActive(player3)).isTrue();
	}

	@Test
	public void testNewRound() {
		playerOrder = new SimultaneousGameFlow(builder.withStaggerNewRound(true).withPassingCondition(Checker.whenPlayer().id().contains("PASSED")));
		assertThat(playerOrder.getPlayersInOrder()).containsExactly(player1, player2, player3);
		when(player1.getId()).thenReturn("PASSED 1");
		when(player2.getId()).thenReturn("PASSED 2");
		when(player3.getId()).thenReturn("PASSED 3");
		assertThat(playerOrder.getCurrentPlayer()).isNull();
	}
}
