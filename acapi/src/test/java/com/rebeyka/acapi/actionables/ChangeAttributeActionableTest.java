package com.rebeyka.acapi.actionables;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.rebeyka.acapi.entities.Attribute;
import com.rebeyka.acapi.entities.Game;
import com.rebeyka.acapi.entities.Playable;
import com.rebeyka.acapi.entities.Types;
import com.rebeyka.acapi.entities.gameflow.Play;
import com.rebeyka.acapi.reference.Target;
import com.rebeyka.acapi.reference.Value;

public class ChangeAttributeActionableTest {

	@Mock
	private Playable mockPlayable;

	@Mock
	private Game mockGame;

	@Mock
	private Play mockPlay;

	@Mock
	private Attribute<Integer> mockAttribute;

	private Actionable newActionable;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.openMocks(this);
		when(mockPlay.getOrigin()).thenReturn(mockPlayable);
		when(mockPlayable.getGame()).thenReturn(mockGame);
		when(mockPlayable.getAttribute("health", Types.INT)).thenReturn(mockAttribute);
		when(mockAttribute.getName()).thenReturn("health");
		when(mockAttribute.getValue()).thenReturn(100);
		ChangeAttributeActionable<Integer> actionable = new ChangeAttributeActionable<>("test", "health",
				p -> p.getAttribute("health", Types.INT).getValue() + 50);
		newActionable = actionable.onTarget(Target.origin()).copy(mockPlay);
	}

	@Test
	public void testExecuteSetsNewValue() {
		newActionable.execute();
		verify(mockAttribute).setValue(150);
	}

	@Test
	public void testGetMessage() {
		newActionable.execute();
		assertThat(newActionable.getMessage())
				.isEqualTo("Changing attribute health on %s to 100".formatted(mockPlayable));
	}

	@Test
	public void testRollbackRestoresOriginalValue() {
		newActionable.execute();
		newActionable.rollback();
		verify(mockAttribute).setValue(100);

	}
}
