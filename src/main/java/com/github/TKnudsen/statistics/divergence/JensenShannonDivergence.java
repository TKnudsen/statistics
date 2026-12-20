package com.github.TKnudsen.statistics.divergence;

/**
 * <p>
 * Calculates the Jensen-Shannon divergence -- a symmetric, smoothed measure
 * of the difference between two probability distributions, built on
 * {@link KullbackLeiblerDivergence}: for {@code m = (a + b) / 2}, the
 * Jensen-Shannon divergence is {@code (KL(a, m) + KL(b, m)) / 2}.
 * </p>
 *
 * <p>
 * The (metric) Jensen-Shannon <em>distance</em> is the square root of this
 * divergence.
 * </p>
 *
 * @since 2018
 */
public class JensenShannonDivergence {

	/**
	 * @return the Jensen-Shannon divergence between {@code a} and {@code b}, or
	 *         {@link Double#NaN} if either array is null
	 * @throws IllegalArgumentException if the arrays differ in length
	 */
	public static double jensenShannonDivergence(double[] a, double[] b) {
		if (a == null || b == null)
			return Double.NaN;

		if (a.length != b.length)
			throw new IllegalArgumentException("JensenShannonDivergence: given arrays have different length");

		double[] mean = new double[a.length];

		for (int i = 0; i < mean.length; i++)
			mean[i] = (a[i] + b[i]) / 2;

		double klA = KullbackLeiblerDivergence.getKullbackLeiblerDivergence(a, mean, true);
		double klB = KullbackLeiblerDivergence.getKullbackLeiblerDivergence(b, mean, true);

		return (klA + klB) * 0.5;
	}

}
