package com.github.TKnudsen.statistics.diversity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.Test;

public class GiniCoefficientTest {

	@Test
	public void perfectlyEqualHistogramHasGiniZero() {
		assertEquals(0.0, GiniCoefficient.getGiniCoefficient(new double[] { 5, 5, 5, 5 }), 1e-12);
	}

	@Test
	public void concentratedHistogramApproachesOne() {
		double gini = GiniCoefficient.getGiniCoefficient(new double[] { 0, 0, 0, 10 });
		assertTrue("expected high inequality, got " + gini, gini > 0.7 && gini < 1.0);
	}

	@Test
	public void emptyHistogramYieldsNaN() {
		assertTrue(Double.isNaN(GiniCoefficient.getGiniCoefficient(new double[0])));
	}

	@Test
	public void allZeroHistogramYieldsNaN() {
		assertTrue(Double.isNaN(GiniCoefficient.getGiniCoefficient(new double[] { 0, 0, 0 })));
	}

	@Test
	public void collectionAndArrayOverloadsAgree() {
		assertEquals(GiniCoefficient.getGiniCoefficient(new double[] { 1, 2, 3, 4 }),
				GiniCoefficient.getGiniCoefficient(Arrays.asList(1.0, 2.0, 3.0, 4.0)), 1e-12);
	}

}
