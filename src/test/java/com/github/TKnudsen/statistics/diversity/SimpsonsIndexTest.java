package com.github.TKnudsen.statistics.diversity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.util.Arrays;

import org.junit.Test;

public class SimpsonsIndexTest {

	@Test
	public void twoEqualCategoriesOfFifty() {
		// D = sum n(n-1) / N(N-1) = (50*49 + 50*49) / (100*99)
		assertEquals((50.0 * 49 + 50 * 49) / (100.0 * 99),
				SimpsonsIndex.calculateSimpsonsIndex(new int[] { 50, 50 }), 1e-12);
	}

	@Test
	public void singleCategoryHasNoDiversity() {
		assertEquals(1.0, SimpsonsIndex.calculateSimpsonsIndex(new int[] { 20 }), 1e-12);
	}

	@Test
	public void fewerThanTwoIndividualsIsZero() {
		assertEquals(0.0, SimpsonsIndex.calculateSimpsonsIndex(new int[] { 0, 0 }), 0.0);
	}

	@Test
	public void indexOfDiversityIsOneMinusD() {
		int[] d = { 3, 3, 3 };
		assertEquals(1 - SimpsonsIndex.calculateSimpsonsIndex(d),
				SimpsonsIndex.calculateSimpsonsIndexOfDiversity(d), 1e-12);
	}

	@Test
	public void negativeCountThrows() {
		assertThrows(IllegalArgumentException.class,
				() -> SimpsonsIndex.calculateSimpsonsIndex(new int[] { 1, -2, 3 }));
	}

	@Test
	public void collectionAndArrayOverloadsAgree() {
		assertEquals(SimpsonsIndex.calculateSimpsonsIndex(new int[] { 1, 2, 3, 4 }),
				SimpsonsIndex.calculateSimpsonsIndex(Arrays.asList(1, 2, 3, 4)), 1e-12);
	}

	@Test
	public void transformToIntDistributionScalesBySmallestPositiveValue() {
		int[] result = SimpsonsIndex.transformToIntDistribution(new double[] { 0.0, 0.2, 0.4 });
		assertEquals(0, result[0]);
		assertEquals(1, result[1]);
		assertEquals(2, result[2]);
	}

}
