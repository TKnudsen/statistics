package com.github.TKnudsen.statistics.diversity;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.Map;

import org.junit.Test;

public class EntropyTest {

	@Test
	public void uniformDistributionHasMaximalEntropy() {
		// 4 equiprobable outcomes -> log2(4) = 2 bits
		assertEquals(2.0, Entropy.calculateEntropy(Arrays.asList(0.25, 0.25, 0.25, 0.25)), 1e-12);
	}

	@Test
	public void certainOutcomeHasZeroEntropy() {
		assertEquals(0.0, Entropy.calculateEntropy(Arrays.asList(1.0, 0.0, 0.0)), 1e-12);
	}

	@Test
	public void emptyOrNullDistributionIsZero() {
		assertEquals(0.0, Entropy.calculateEntropy((Map<String, Double>) null), 0.0);
		assertEquals(0.0, Entropy.calculateEntropy(Map.of()), 0.0);
	}

	@Test
	public void mapOverloadDelegatesToValues() {
		assertEquals(1.0, Entropy.calculateEntropy(Map.of("a", 0.5, "b", 0.5)), 1e-12);
	}

}
