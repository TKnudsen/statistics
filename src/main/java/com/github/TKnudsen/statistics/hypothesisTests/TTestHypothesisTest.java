package com.github.TKnudsen.statistics.hypothesisTests;

/**
 * Student's t-test family: one-sample, independent two-sample (both equal-
 * and unequal-variance/Welch), and paired.
 *
 * @since 2026
 */
public class TTestHypothesisTest {

	private final org.apache.commons.math3.stat.inference.TTest tTest = new org.apache.commons.math3.stat.inference.TTest();

	/** @return the t statistic for testing whether {@code sample}'s mean equals {@code mu} */
	public double oneSampleT(double mu, double[] sample) {
		return tTest.t(mu, sample);
	}

	/** @return the p-value for testing whether {@code sample}'s mean equals {@code mu} */
	public double oneSamplePValue(double mu, double[] sample) {
		return tTest.tTest(mu, sample);
	}

	/** @return the t statistic for the independent two-sample test assuming equal variances */
	public double twoSampleT(double[] sample1, double[] sample2) {
		return tTest.homoscedasticT(sample1, sample2);
	}

	/** @return the p-value for the independent two-sample test assuming equal variances */
	public double twoSamplePValue(double[] sample1, double[] sample2) {
		return tTest.homoscedasticTTest(sample1, sample2);
	}

	/** @return the t statistic for Welch's test (independent samples, unequal variances) */
	public double welchT(double[] sample1, double[] sample2) {
		return tTest.t(sample1, sample2);
	}

	/** @return the p-value for Welch's test (independent samples, unequal variances) */
	public double welchPValue(double[] sample1, double[] sample2) {
		return tTest.tTest(sample1, sample2);
	}

	/** @return the t statistic for the paired test (two measurements per subject) */
	public double pairedT(double[] sample1, double[] sample2) {
		return tTest.pairedT(sample1, sample2);
	}

	/** @return the p-value for the paired test (two measurements per subject) */
	public double pairedPValue(double[] sample1, double[] sample2) {
		return tTest.pairedTTest(sample1, sample2);
	}

}
