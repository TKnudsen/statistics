package com.github.TKnudsen.statistics.hypothesisTests;

/**
 * Chi-square goodness-of-fit and independence tests.
 *
 * <p>
 * Distinct from {@link com.github.TKnudsen.statistics.distributions.ChiSquare}, which
 * computes the plain chi-square statistic/distribution rather than running a
 * full hypothesis test.
 * </p>
 *
 * @since 2026
 */
public class ChiSquareHypothesisTest {

	private final org.apache.commons.math3.stat.inference.ChiSquareTest chiSquareTest = new org.apache.commons.math3.stat.inference.ChiSquareTest();

	/** @return the chi-square statistic for {@code observed} against {@code expected} category frequencies */
	public double goodnessOfFitStatistic(double[] expected, long[] observed) {
		return chiSquareTest.chiSquare(expected, observed);
	}

	/** @return the p-value for testing whether {@code observed} matches {@code expected} category frequencies */
	public double goodnessOfFitPValue(double[] expected, long[] observed) {
		return chiSquareTest.chiSquareTest(expected, observed);
	}

	/** @return the chi-square statistic for independence of the two categorical variables forming {@code contingencyTable} */
	public double independenceStatistic(long[][] contingencyTable) {
		return chiSquareTest.chiSquare(contingencyTable);
	}

	/** @return the p-value for testing independence of the two categorical variables forming {@code contingencyTable} */
	public double independencePValue(long[][] contingencyTable) {
		return chiSquareTest.chiSquareTest(contingencyTable);
	}

}
