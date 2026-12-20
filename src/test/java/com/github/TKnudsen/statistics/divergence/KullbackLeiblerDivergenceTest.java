package com.github.TKnudsen.statistics.divergence;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class KullbackLeiblerDivergenceTest {

	private static final double[] P = { 0.2, 0.3, 0.5 };
	private static final double[] Q = { 0.5, 0.25, 0.25 };

	@Test
	public void divergenceFromItselfIsZero() {
		assertEquals(0.0, KullbackLeiblerDivergence.getKullbackLeiblerDivergence(P, P, true), 1e-12);
	}

	@Test
	public void isAsymmetric() {
		double pq = KullbackLeiblerDivergence.getKullbackLeiblerDivergence(P, Q, true);
		double qp = KullbackLeiblerDivergence.getKullbackLeiblerDivergence(Q, P, true);
		assertTrue("KL divergence should not be symmetric", Math.abs(pq - qp) > 1e-6);
	}

	@Test
	public void zeroProbabilityDrivesDivergenceToInfinityWhenNotHandled() {
		assertEquals(Double.POSITIVE_INFINITY, KullbackLeiblerDivergence
				.getKullbackLeiblerDivergence(new double[] { 0.0, 1.0 }, new double[] { 0.5, 0.5 }, false), 0.0);
	}

	@Test
	public void zeroProbabilityIsSmoothedWhenHandled() {
		assertTrue(Double.isFinite(KullbackLeiblerDivergence.getKullbackLeiblerDivergence(new double[] { 0.0, 1.0 },
				new double[] { 0.5, 0.5 }, true)));
	}

	@Test
	public void nullArgumentYieldsNaN() {
		assertTrue(Double.isNaN(KullbackLeiblerDivergence.getKullbackLeiblerDivergence(null, Q, true)));
	}

}
