package com.github.TKnudsen.statistics.hypothesisTests;

/**
 * G-test (likelihood-ratio alternative to the chi-square test for
 * categorical/count data).
 *
 * @since 2026
 */
public class GTestHypothesisTest {

	private final org.apache.commons.math3.stat.inference.GTest gTest = new org.apache.commons.math3.stat.inference.GTest();

	/** @return the G statistic for {@code observed} against {@code expected} category frequencies */
	public double goodnessOfFitStatistic(double[] expected, long[] observed) {
		return gTest.g(expected, observed);
	}

	/** @return the p-value for testing whether {@code observed} matches {@code expected} category frequencies */
	public double goodnessOfFitPValue(double[] expected, long[] observed) {
		return gTest.gTest(expected, observed);
	}

	/** @return the p-value for testing whether the two observed count sets come from the same underlying distribution */
	public double dataSetsComparisonPValue(long[] observed1, long[] observed2) {
		return gTest.gTestDataSetsComparison(observed1, observed2);
	}

}
