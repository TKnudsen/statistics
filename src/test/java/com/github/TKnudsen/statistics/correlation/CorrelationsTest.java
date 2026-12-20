package com.github.TKnudsen.statistics.correlation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.junit.Test;

public class CorrelationsTest {

	private static final double[] A = { 1, 2, 3, 4, 5 };
	private static final double[] B = { 2, 4, 5, 4, 5 };

	@Test
	public void blendIsTheMeanOfPearsonAndSpearman() {
		double pearson = Correlations.pearson(A, B);
		double spearman = Correlations.spearman(A, B);

		assertEquals((pearson + spearman) * 0.5, Correlations.compute(A, B), 1e-12);
	}

	@Test
	public void collectionAndArrayOverloadsAgree() {
		assertEquals(Correlations.compute(A, B),
				Correlations.compute(Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0), Arrays.asList(2.0, 4.0, 5.0, 4.0, 5.0),
						Correlations.MIN_CORRELATION_SAMPLE_SIZE),
				1e-12);
	}

	@Test
	public void belowMinimumSampleSizeYieldsNaN() {
		assertTrue(Double.isNaN(Correlations.compute(new double[] { 1, 2 }, new double[] { 2, 3 })));
	}

	@Test
	public void differentSizesThrow() {
		assertThrows(DimensionMismatchException.class,
				() -> Correlations.pearson(Arrays.asList(1.0, 2.0, 3.0), Arrays.asList(1.0, 2.0)));
	}

	@Test
	public void differentLengthArraysThrow() {
		assertThrows(DimensionMismatchException.class,
				() -> Correlations.pearson(new double[] { 1, 2, 3 }, new double[] { 1, 2 }));
	}

	@Test
	public void minimumSizeBelowThreeThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> Correlations.compute(Arrays.asList(1.0, 2.0, 3.0), Arrays.asList(1.0, 2.0, 3.0), 2));
	}

	@Test
	public void nullArrayYieldsNaNInsteadOfThrowing() {
		assertTrue(Double.isNaN(Correlations.compute(null, B)));
		assertTrue(Double.isNaN(Correlations.pearson(A, null)));
		assertTrue(Double.isNaN(Correlations.spearman((double[]) null, (double[]) null)));
	}

	@Test
	public void flagsSelectSingleMeasure() {
		assertEquals(Correlations.pearson(A, B), Correlations.compute(
				Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0), Arrays.asList(2.0, 4.0, 5.0, 4.0, 5.0), true, false, 3), 1e-12);
		assertEquals(Correlations.spearman(A, B), Correlations.compute(
				Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0), Arrays.asList(2.0, 4.0, 5.0, 4.0, 5.0), false, true, 3), 1e-12);
	}

}
