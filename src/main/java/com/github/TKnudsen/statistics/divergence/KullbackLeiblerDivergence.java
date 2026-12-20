package com.github.TKnudsen.statistics.divergence;

/**
 * <p>
 * Measure for the difference between two probability distributions, also
 * referred to as relative entropy.
 *
 * References, according to Wikipedia:
 *
 * Kullback, S.; Leibler, R.A. (1951). "On information and sufficiency". Annals
 * of Mathematical Statistics. 22 (1). doi:10.1214/aoms/1177729694. MR 0039968.
 *
 * Kullback, S. (1959), Information Theory and Statistics, John Wiley and Sons.
 * Republished by Dover Publications in 1968; reprinted in 1978: ISBN
 * 0-8446-5625-9.
 * </p>
 *
 * @since 2018
 */
public class KullbackLeiblerDivergence {

	private static final double ZERO_REPLACEMENT = 0.00001;

	/**
	 * @param handleZeroToInfinityProblem if true, a zero probability is replaced
	 *                                    by a small epsilon instead of driving the
	 *                                    divergence to infinity
	 */
	public static double getKullbackLeiblerDivergence(double[] o1, double[] o2, boolean handleZeroToInfinityProblem) {
		if (o1 == null || o2 == null)
			return Double.NaN;

		if (o1.length != o2.length)
			throw new IllegalArgumentException("KullbackLeiblerDivergence: given arrays have different length");

		double klDivergence = 0.0;

		for (int i = 0; i < o1.length; ++i) {
			double a = o1[i];
			if (handleZeroToInfinityProblem) {
				if (a >= 0.0 && a <= ZERO_REPLACEMENT)
					a = ZERO_REPLACEMENT;
			} else if (a == 0.0)
				return Double.POSITIVE_INFINITY;

			double b = o2[i];
			if (handleZeroToInfinityProblem) {
				if (b >= 0.0 && b <= ZERO_REPLACEMENT)
					b = ZERO_REPLACEMENT;
			} else if (b == 0.0)
				return Double.POSITIVE_INFINITY;

			klDivergence += a * Math.log(a / b);
		}

		return klDivergence;
	}

}
