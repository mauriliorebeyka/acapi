package com.rebeyka.acapi.reference;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.rebeyka.acapi.entities.Attribute;
import com.rebeyka.acapi.entities.Playable;
import com.rebeyka.acapi.entities.Types;

public class AttributeValueTest {

    @Mock
    private Attribute<Integer> mockAttribute;

    @Mock
    private Attribute<Integer> mockRawAttribute;

    @Mock
    private Playable mockPlayable;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAttributeValue() {
        when(mockAttribute.getValue()).thenReturn(100);
        when(mockAttribute.getMinValue()).thenReturn(50);
        when(mockAttribute.getMaxValue()).thenReturn(160);
        when(mockAttribute.getInitialValue()).thenReturn(75);
        when(mockRawAttribute.getValue()).thenReturn(200);
        when(mockRawAttribute.getMinValue()).thenReturn(100);
        when(mockRawAttribute.getMaxValue()).thenReturn(300);
        when(mockRawAttribute.getInitialValue()).thenReturn(140);
        when(mockPlayable.getAttribute("health", Types.INT)).thenReturn(mockAttribute);
        when(mockPlayable.getRawAttribute("health", Types.INT)).thenReturn(mockRawAttribute);

        when(mockPlayable.getAttribute("health", Types.INT)).thenReturn(mockAttribute);
        when(mockPlayable.getRawAttribute("health", Types.INT)).thenReturn(mockRawAttribute);
        AttributeValue<Integer> attributeValue = new AttributeValue<>("health", Types.INT);
        
        assertThat(attributeValue.getValue().getValue(mockPlayable)).isEqualTo(100);
        assertThat(attributeValue.min().getValue().getValue(mockPlayable)).isEqualTo(50);
        assertThat(attributeValue.max().getValue().getValue(mockPlayable)).isEqualTo(160);
        assertThat(attributeValue.initial().getValue().getValue(mockPlayable)).isEqualTo(75);  

        assertThat(attributeValue.raw().getValue().getValue(mockPlayable)).isEqualTo(200);
        assertThat(attributeValue.raw().min().getValue().getValue(mockPlayable)).isEqualTo(100);
        assertThat(attributeValue.raw().max().getValue().getValue(mockPlayable)).isEqualTo(300);
        assertThat(attributeValue.raw().initial().getValue().getValue(mockPlayable)).isEqualTo(140);
    }
}
