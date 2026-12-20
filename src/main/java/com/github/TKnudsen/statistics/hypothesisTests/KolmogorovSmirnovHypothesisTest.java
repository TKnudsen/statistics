package com.github.TKnudsen.statistics.hypothesisTests;

import org.apache.commons.math3.distribution.RealDistribution;

/**
 * Kolmogorov-Smirnov test: compares a sample against a theoretical
 * continuous distribution, or two empirical samples against each other.
 *
 * @since 2026
 */
public class KolmogorovSmirnovHypothesisTest {

	private final org.apache.commons.math3.stat.inference.KolmogorovSmirnovTest ksTest = new org.apache.commons.math3.stat.inference.KolmogorovSmirnovTest();

	/** @return the KS statistic between {@code sample} and the theoretical {@code distribution} */
	public double statistic(RealDistribution distribution, double[] sample) {
		return ksTest.kolmogorovSmirnovStatistic(distribution, sample);
	}

	/** @return the p-value for testing whether {@code sample} is drawn from {@code distribution} */
	public double pValue(RealDistribution distribution, double[] sample) {
		return ksTest.kolmogorovSmirnovTest(distribution, sample);
	}

	/** @return the KS statistic between the two empirical samples */
	public double statistic(double[] sample1, double[] sample2) {
		return ksTest.kolmogorovSmirnovStatistic(sample1, sample2);
	}

	/** @return the p-value for testing whether the two empirical samples are drawn from the same distribution */
	public double pValue(double[] sample1, double[] sample2) {
		return ksTest.kolmogorovSmirnovTest(sample1, sample2);
	}

}
