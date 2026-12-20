package com.github.TKnudsen.statistics.divergence;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class JensenShannonDivergenceTest {

	private static final double[] P = { 0.2, 0.3, 0.5 };
	private static final double[] Q = { 0.5, 0.25, 0.25 };

	@Test
	public void divergenceFromItselfIsZero() {
		assertEquals(0.0, JensenShannonDivergence.jensenShannonDivergence(P, P), 1e-12);
	}

	@Test
	public void isSymmetric() {
		assertEquals(JensenShannonDivergence.jensenShannonDivergence(P, Q),
				JensenShannonDivergence.jensenShannonDivergence(Q, P), 1e-12);
	}

	@Test
	public void isBoundedByLn2() {
		assertTrue(JensenShannonDivergence.jensenShannonDivergence(P, Q) <= Math.log(2) + 1e-9);
	}

	@Test
	public void matchesTheDefinitionOnTheRawKullbackLeiblerDivergence() {
		// JSD(P,Q) = 0.5*KL(P,M) + 0.5*KL(Q,M) with M = (P+Q)/2 -- NOT sqrt(KL).
		double[] m = new double[P.length];
		for (int i = 0; i < m.length; i++)
			m[i] = (P[i] + Q[i]) / 2;

		double expected = 0.5 * KullbackLeiblerDivergence.getKullbackLeiblerDivergence(P, m, true)
				+ 0.5 * KullbackLeiblerDivergence.getKullbackLeiblerDivergence(Q, m, true);

		assertEquals(expected, JensenShannonDivergence.jensenShannonDivergence(P, Q), 1e-12);
	}

	@Test
	public void nullArgumentYieldsNaN() {
		assertTrue(Double.isNaN(JensenShannonDivergence.jensenShannonDivergence(null, Q)));
		assertTrue(Double.isNaN(JensenShannonDivergence.jensenShannonDivergence(P, null)));
	}

	@Test
	public void lengthMismatchThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> JensenShannonDivergence.jensenShannonDivergence(new double[] { 0.5, 0.5 },
						new double[] { 0.3, 0.3, 0.4 }));
	}

}
