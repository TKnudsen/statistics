package com.github.TKnudsen.statistics;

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

	public static double jensenShannonDivergence(double[] a, double[] b) {
		double[] mean = new double[a.length];

		for (int i = 0; i < mean.length; i++)
			mean[i] = (a[i] + b[i]) / 2;

		double klA = KullbackLeiblerDivergence.getKullbackLeiblerDivergence(a, mean, true);
		double klB = KullbackLeiblerDivergence.getKullbackLeiblerDivergence(b, mean, true);

		return (klA + klB) * 0.5;
	}

}
