package com.github.TKnudsen.statistics.hypothesisTests;

import java.util.Collection;

import org.apache.commons.math3.stat.inference.OneWayAnova;

/**
 * One-way ANOVA.
 *
 * @since 2013
 */
public class AnovaTest {

	private OneWayAnova anova;

	public AnovaTest() {
		anova = new OneWayAnova();
	}

	public double getFValue(Collection<double[]> data) {
		return anova.anovaFValue(data);
	}

	public double getPValue(Collection<double[]> data) {
		return anova.anovaPValue(data);
	}

	public boolean test(Collection<double[]> data, double alpha) {
		return anova.anovaTest(data, alpha);
	}

}
