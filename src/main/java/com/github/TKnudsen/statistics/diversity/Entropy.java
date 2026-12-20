package com.github.TKnudsen.statistics.diversity;

import java.util.Collection;
import java.util.Map;

/**
 * Shannon entropy of a value distribution.
 *
 * <p>
 * The input is assumed to already be a probability distribution (values in
 * [0, 1] summing to 1); this class does not normalize its input. Passing raw
 * counts or unnormalized weights yields a value that is not the Shannon
 * entropy.
 * </p>
 *
 * @since 2016
 */
public class Entropy {

	public static double calculateEntropy(Map<String, Double> labelDistribution) {
		if (labelDistribution == null || labelDistribution.size() == 0)
			return 0;

		return calculateEntropy(labelDistribution.values());
	}

	public static double calculateEntropy(Collection<? extends Number> distribution) {
		if (distribution == null || distribution.size() == 0)
			return 0;

		double entropy = 0.0;
		for (Number d : distribution)
			if (d.doubleValue() > 0)
				entropy -= (d.doubleValue() * Math.log(d.doubleValue()));

		entropy /= Math.log(2.0);

		return entropy;
	}

}
