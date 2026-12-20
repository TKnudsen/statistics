package com.github.TKnudsen.statistics.correlation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.junit.Test;

public class PearsonCorrelationTest {

	@Test
	public void perfectPositiveCorrelation() {
		assertEquals(1.0,
				PearsonCorrelation.pearsonsCorrelation(Arrays.asList(1.0, 2.0, 3.0, 4.0), Arrays.asList(2.0, 4.0, 6.0, 8.0)),
				1e-12);
	}

	@Test
	public void perfectNegativeCorrelation() {
		assertEquals(-1.0,
				PearsonCorrelation.pearsonsCorrelation(new double[] { 1, 2, 3, 4 }, new double[] { 8, 6, 4, 2 }), 1e-12);
	}

	@Test
	public void zeroVarianceYieldsNaN() {
		assertTrue(Double.isNaN(
				PearsonCorrelation.pearsonsCorrelation(new double[] { 1, 1, 1 }, new double[] { 2, 4, 6 })));
	}

	@Test
	public void nullArgumentYieldsNaN() {
		assertTrue(Double.isNaN(PearsonCorrelation.pearsonsCorrelation(null, new double[] { 1, 2, 3 })));
	}

	@Test
	public void lengthMismatchThrows() {
		assertThrows(DimensionMismatchException.class,
				() -> PearsonCorrelation.pearsonsCorrelation(new double[] { 1, 2 }, new double[] { 1, 2, 3 }));
	}

}
