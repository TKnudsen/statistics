package com.github.TKnudsen.statistics;

import java.util.Collection;

/**
 * Gini coefficient of a histogram (a measure of statistical dispersion).
 *
 * @since 2013
 */
public class GiniCoefficient {

	/**
	 * Calculates the Gini coefficient of a histogram (a measure of statistical
	 * dispersion): 0 means the histogram is perfectly uniform/equal, 1 means
	 * maximal inequality (all mass concentrated in a single bin).
	 *
	 * @return the Gini coefficient, or {@link Double#NaN} if {@code histogram}
	 *         is empty or all its values are zero (nothing to distribute)
	 */
	public static double getGiniCoefficient(double[] histogram) {
		int n = histogram.length;
		if (n == 0)
			return Double.NaN;

		double numerator = 0;
		double sum = 0;

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++)
				numerator += Math.abs(histogram[i] - histogram[j]);
			sum += histogram[i];
		}

		if (sum == 0)
			return Double.NaN;

		return numerator / (2 * n * sum);
	}

	/**
	 * Calculates the Gini coefficient of a histogram (a measure of statistical
	 * dispersion): 0 means the histogram is perfectly uniform/equal, 1 means
	 * maximal inequality (all mass concentrated in a single bin).
	 *
	 * @return the Gini coefficient, or {@link Double#NaN} if {@code histogram}
	 *         is empty or all its values are zero (nothing to distribute)
	 */
	public static double getGiniCoefficient(Collection<Double> histogram) {
		int n = histogram.size();
		if (n == 0)
			return Double.NaN;

		double numerator = 0;
		double sum = 0;

		for (double i : histogram) {
			for (double j : histogram)
				numerator += Math.abs(i - j);
			sum += i;
		}

		if (sum == 0)
			return Double.NaN;

		return numerator / (2 * n * sum);
	}

}
