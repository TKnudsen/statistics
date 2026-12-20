package com.github.TKnudsen.statistics.correlation;

import java.util.List;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.stat.correlation.PearsonsCorrelation;

/**
 * Pearson product-moment correlation coefficient between two series.
 *
 * @since 2013
 */
public class PearsonCorrelation {

	/**
	 * Pearson product-moment correlation coefficient between two equal-length
	 * series.
	 *
	 * @return the correlation coefficient, or {@link Double#NaN} if either series
	 *         has zero variance (a constant series has no linear correlation to
	 *         measure)
	 */
	public static double pearsonsCorrelation(List<Double> series1, List<Double> series2) {
		return pearsonsCorrelation(toArray(series1), toArray(series2));
	}

	/**
	 * Pearson product-moment correlation coefficient between two equal-length
	 * arrays.
	 *
	 * @return the correlation coefficient, {@link Double#NaN} if either array is
	 *         null, or {@link Double#NaN} if either array has zero variance
	 * @throws DimensionMismatchException if the arrays differ in length
	 */
	public static double pearsonsCorrelation(double[] series1, double[] series2) {
		if (series1 == null || series2 == null)
			return Double.NaN;

		if (series1.length != series2.length)
			throw new DimensionMismatchException(series1.length, series2.length);

		return new PearsonsCorrelation().correlation(series1, series2);
	}

	private static double[] toArray(List<Double> values) {
		double[] array = new double[values.size()];
		for (int i = 0; i < array.length; i++)
			array[i] = values.get(i);
		return array;
	}

}
