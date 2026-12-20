package com.github.TKnudsen.statistics.hypothesisTests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.apache.commons.math3.distribution.NormalDistribution;
import org.junit.Test;

/**
 * Shape checks for the Apache Commons Math wrappers: a close match yields a
 * high p-value (do not reject), a clear mismatch yields a p-value near zero.
 */
public class HypothesisTestsTest {

	@Test
	public void oneSampleT() {
		TTestHypothesisTest t = new TTestHypothesisTest();
		double[] sample = { 9.8, 10.2, 9.9, 10.1, 10.0, 9.95, 10.05 };
		assertTrue(t.oneSamplePValue(10.0, sample) > 0.5);
		assertTrue(t.oneSamplePValue(50.0, sample) < 1e-6);
	}

	@Test
	public void pairedT() {
		TTestHypothesisTest t = new TTestHypothesisTest();
		double[] before = { 1, 2, 3, 4, 5 };
		double[] after = { 2, 3, 4, 5, 6 }; // consistent +1 shift
		assertTrue(t.pairedPValue(before, after) < 1e-6);
	}

	@Test
	public void anova() {
		AnovaHypothesisTest anova = new AnovaHypothesisTest();
		var similar = Arrays.asList(new double[] { 8, 9, 8, 7 }, new double[] { 8, 7, 8, 9 },
				new double[] { 9, 8, 8, 8 });
		var different = Arrays.asList(new double[] { 1, 1, 2, 1 }, new double[] { 9, 10, 9, 10 },
				new double[] { 50, 51, 50, 49 });
		assertTrue(anova.getPValue(similar) > 0.5);
		assertTrue(anova.getPValue(different) < 1e-6);
	}

	@Test
	public void chiSquareGoodnessOfFit() {
		ChiSquareHypothesisTest chi = new ChiSquareHypothesisTest();
		double[] expected = { 25, 25, 25, 25 };
		assertTrue(chi.goodnessOfFitPValue(expected, new long[] { 24, 26, 25, 25 }) > 0.5);
		assertTrue(chi.goodnessOfFitPValue(expected, new long[] { 90, 5, 3, 2 }) < 1e-6);
	}

	@Test
	public void chiSquareIndependence() {
		ChiSquareHypothesisTest chi = new ChiSquareHypothesisTest();
		long[][] independent = { { 50, 50 }, { 50, 50 } };
		long[][] associated = { { 90, 10 }, { 10, 90 } };
		assertTrue(chi.independencePValue(independent) > 0.9);
		assertTrue(chi.independencePValue(associated) < 1e-6);
	}

	@Test
	public void kolmogorovSmirnov() {
		KolmogorovSmirnovHypothesisTest ks = new KolmogorovSmirnovHypothesisTest();
		double[] normalish = { -1.2, -0.5, 0.1, 0.3, 0.8, 1.1, -0.2, 0.4, -0.9, 0.6 };
		assertTrue(ks.pValue(new NormalDistribution(0, 1), normalish) > 0.1);
		double[] shifted = Arrays.stream(normalish).map(x -> x + 20).toArray();
		assertTrue(ks.pValue(new NormalDistribution(0, 1), shifted) < 1e-6);
	}

	@Test
	public void gTest() {
		GTestHypothesisTest g = new GTestHypothesisTest();
		double[] expected = { 25, 25, 25, 25 };
		assertTrue(g.goodnessOfFitPValue(expected, new long[] { 24, 26, 25, 25 }) > 0.5);
		assertTrue(g.goodnessOfFitPValue(expected, new long[] { 90, 5, 3, 2 }) < 1e-6);
	}

	@Test
	public void chiSquareTestIsDistinctFromTheStatisticHelper() {
		// sanity: the wrapper name intentionally shadows nothing it shouldn't
		assertEquals(0.0, new ChiSquareHypothesisTest().goodnessOfFitStatistic(new double[] { 10, 10 }, new long[] { 10, 10 }),
				1e-9);
	}

}
