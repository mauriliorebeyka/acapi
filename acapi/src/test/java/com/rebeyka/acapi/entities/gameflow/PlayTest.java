package com.rebeyka.acapi.entities.gameflow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.rebeyka.acapi.check.Checkable;
import com.rebeyka.acapi.entities.Playable;

class PlayTest {

	@Mock
	private Playable firstTarget;

	@Mock
	private Playable secondTarget;

	@Mock
	private Playable thirdTarget;

	@Mock
	private Checkable<Playable> firstChecker;

	@Mock
	private Checkable<Playable> secondChecker;

	@BeforeEach
	void setup() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testAreTargetsValidReusesLastChecker() {
		when(firstChecker.check(firstTarget)).thenReturn(true);
		when(secondChecker.check(secondTarget)).thenReturn(true);
		when(secondChecker.check(thirdTarget)).thenReturn(true);
		List<Playable> targets = List.of(firstTarget, secondTarget, thirdTarget);

		Play play = new Play.Builder()
				.id("play")
				.targets(targets)
				.validTargets(List.of(firstChecker, secondChecker))
				.build();

		assertThat(play.areTargetsValid()).isTrue();
		verify(firstChecker).check(firstTarget);
		verify(secondChecker).check(secondTarget);
		verify(secondChecker).check(thirdTarget);
		verifyNoMoreInteractions(firstChecker, secondChecker);
	}

	@Test
	public void testAreTargetsValidWithNoTargets() {
		Play play = new Play.Builder()
				.id("play")
				.targets(Collections.emptyList())
				.build();

		assertThat(play.areTargetsValid()).isTrue();
		verifyNoMoreInteractions(firstChecker, secondChecker);
	}
}
