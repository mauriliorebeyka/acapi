package com.rebeyka.acapi.reference;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import com.rebeyka.acapi.entities.Attribute;
import com.rebeyka.acapi.entities.ExecutionStack;
import com.rebeyka.acapi.entities.Game;
import com.rebeyka.acapi.entities.Playable;
import com.rebeyka.acapi.entities.Types;

public class ValueTest {

    @Test
    public void testValue() {
        assertThat(Value.value(5).getValue(null)).isEqualTo(5);
    }

    @Test
    public void testStack() {
        Playable mockPlayable = mock(Playable.class);
        Game mockGame = mock(Game.class);
        ExecutionStack mockExecutionStack = mock(ExecutionStack.class);

        when(mockPlayable.getGame()).thenReturn(mockGame);
        when(mockGame.getExecutionStack()).thenReturn(mockExecutionStack);
        when(mockExecutionStack.pop(Types.INT)).thenReturn(10);

        assertThat(Value.stack(Types.INT).getValue(mockPlayable)).isEqualTo(10);
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    @Test
    public void testAttribute() {
        Playable mockPlayable = mock(Playable.class);
        Attribute mockAttribute = mock(Attribute.class);

        when(mockPlayable.getAttribute("health", Types.INT)).thenReturn(mockAttribute);
        when(mockAttribute.getValue()).thenReturn(10);
        Game mockGame = mock(Game.class);

        when(mockPlayable.getGame()).thenReturn(mockGame);

        assertThat(Value.attribute("health", Types.INT).getValue().getValue(mockPlayable)).isEqualTo(10);
    }
}
