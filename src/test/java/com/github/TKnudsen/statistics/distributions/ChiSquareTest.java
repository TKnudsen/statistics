package com.github.TKnudsen.statistics.distributions;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ChiSquareTest {

	@Test
	public void simpleStatistic() {
		// (70 - 0.6*100)^2 / (0.6*100) = 100 / 60
		assertEquals(100.0 / 60.0, ChiSquare.calculateSimpleChiSquare(100, 70, 0.6), 1e-12);
	}

	@Test
	public void cumulativeProbabilityMatchesKnownCriticalValue() {
		// chi-square(df=1) critical value at 0.95 is ~3.841
		assertEquals(0.95, ChiSquare.chiSquareDistribution(1, 3.841458820694124), 1e-6);
	}

	@Test
	public void cumulativeProbabilityAtZeroIsZero() {
		assertEquals(0.0, ChiSquare.chiSquareDistribution(1, 0.0), 0.0);
	}

}
