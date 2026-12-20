package com.github.TKnudsen.statistics.correlation;

import java.util.List;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.stat.correlation.SpearmansCorrelation;

/**
 * Spearman's rank correlation coefficient between two series -- measures
 * monotonic (not necessarily linear) association, unlike
 * {@link PearsonCorrelation}.
 *
 * @since 2026
 */
public class SpearmanCorrelation {

	/**
	 * Spearman's rank correlation coefficient between two equal-length series.
	 *
	 * @return the correlation coefficient, or {@link Double#NaN} if either series
	 *         has zero variance in its ranks (a constant series has no monotonic
	 *         association to measure)
	 */
	public static double spearmansCorrelation(List<Double> series1, List<Double> series2) {
		return spearmansCorrelation(toArray(series1), toArray(series2));
	}

	/**
	 * Spearman's rank correlation coefficient between two equal-length arrays.
	 *
	 * @return the correlation coefficient, {@link Double#NaN} if either array is
	 *         null, or {@link Double#NaN} if either array has zero variance in
	 *         its ranks
	 * @throws DimensionMismatchException if the arrays differ in length
	 */
	public static double spearmansCorrelation(double[] series1, double[] series2) {
		if (series1 == null || series2 == null)
			return Double.NaN;

		if (series1.length != series2.length)
			throw new DimensionMismatchException(series1.length, series2.length);

		return new SpearmansCorrelation().correlation(series1, series2);
	}

	private static double[] toArray(List<Double> values) {
		double[] array = new double[values.size()];
		for (int i = 0; i < array.length; i++)
			array[i] = values.get(i);
		return array;
	}

}
