package com.github.TKnudsen.statistics.distributions;

import org.apache.commons.math3.distribution.ChiSquaredDistribution;

/**
 * Chi-square statistic and distribution helpers.
 *
 * @since 2013
 */
public class ChiSquare {

	/**
	 * The chi-square statistic for a single observed/expected pair: the
	 * standard {@code (observed - expected)^2 / expected} term.
	 *
	 * @param count          the total count the expectancy rate applies to
	 * @param selected       the observed count
	 * @param expectancyRate the expected fraction of {@code count}
	 */
	public static double calculateSimpleChiSquare(int count, int selected, double expectancyRate) {
		double expectancy = expectancyRate * count;

		return (selected - expectancy) * (selected - expectancy) / expectancy;
	}

	/**
	 * Cumulative probability of the chi-square distribution with
	 * {@code degreeOfFreedom} degrees of freedom, at {@code value}.
	 */
	public static double chiSquareDistribution(double degreeOfFreedom, double value) {
		return new ChiSquaredDistribution(degreeOfFreedom).cumulativeProbability(value);
	}

}
