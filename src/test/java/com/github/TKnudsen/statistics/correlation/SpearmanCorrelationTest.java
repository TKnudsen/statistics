package com.github.TKnudsen.statistics.correlation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.junit.Test;

public class SpearmanCorrelationTest {

	@Test
	public void monotonicButNonlinearIsPerfectRankCorrelation() {
		// y = x^2 over positive x: not linear, but strictly monotonic
		assertEquals(1.0,
				SpearmanCorrelation.spearmansCorrelation(new double[] { 1, 2, 3, 4 }, new double[] { 1, 4, 9, 16 }),
				1e-12);
	}

	@Test
	public void nullArgumentYieldsNaN() {
		assertTrue(Double.isNaN(SpearmanCorrelation.spearmansCorrelation(null, new double[] { 1, 2, 3 })));
	}

	@Test
	public void lengthMismatchThrows() {
		assertThrows(DimensionMismatchException.class,
				() -> SpearmanCorrelation.spearmansCorrelation(new double[] { 1, 2 }, new double[] { 1, 2, 3 }));
	}

}
