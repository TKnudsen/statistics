package com.github.TKnudsen.statistics.correlation;

import java.util.Collection;
import java.util.Objects;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.stat.correlation.PearsonsCorrelation;
import org.apache.commons.math3.stat.correlation.SpearmansCorrelation;

/**
 * Utility class for computing Pearson and Spearman correlations between two
 * collections or arrays of equal length.
 *
 * <p>
 * Entry points:
 * </p>
 * <ul>
 * <li>{@link #compute} -- average of Pearson and Spearman, with NaN fallback to
 * whichever measure is available</li>
 * <li>{@link #pearson} -- Pearson correlation only</li>
 * <li>{@link #spearman} -- Spearman correlation only</li>
 * </ul>
 *
 * <p>
 * All methods accept either {@code Collection<? extends Number>} or
 * {@code double[]}. Callers with arrays already in hand should prefer the array
 * overloads to avoid redundant conversion.
 * </p>
 *
 * <p>
 * All methods return {@code Double.NaN} when input is too small or the result
 * is undefined. A minimum size of 2 is enforced; note that size 2 always yields
 * a perfect correlation.
 * </p>
 *
 * <p>
 * Error-handling contract matches {@link PearsonCorrelation} and
 * {@link SpearmanCorrelation}: the array overloads return {@code Double.NaN}
 * for a {@code null} array (rather than throwing), and a length mismatch
 * throws {@link DimensionMismatchException} (rather than
 * {@code IllegalArgumentException}). The collection overloads still throw
 * {@link NullPointerException} for a {@code null} collection, since there is
 * no array to fall back to a {@code NaN} for.
 * </p>
 *
 * <p>
 * <b>Thread safety:</b> {@code correlation(double[], double[])} on both
 * Commons Math classes is a pure computation over the given arrays -- no
 * instance state is populated or reused across calls -- so a fresh instance
 * is created per call, exactly as {@link PearsonCorrelation} and
 * {@link SpearmanCorrelation} already do.
 * </p>
 *
 * @since 2026
 */
public class Correlations {

	/**
	 * Minimum number of paired samples required to compute a meaningful
	 * correlation. Size 2 always yields a perfect correlation and is therefore
	 * excluded.
	 */
	public static final int MIN_CORRELATION_SAMPLE_SIZE = 3;

	private Correlations() {
	}

	// -----------------------------------------------------------------------
	// Collection-based public API
	// -----------------------------------------------------------------------

	/**
	 * Computes the average of Pearson and Spearman correlations. Falls back to
	 * whichever measure is available if one returns {@code NaN}.
	 *
	 * @param values1     first collection; must not be null
	 * @param values2     second collection; must not be null, must equal values1 in
	 *                    size
	 * @param minimumSize minimum number of elements required; must be
	 *                    &ge; {@link #MIN_CORRELATION_SAMPLE_SIZE}
	 * @return average correlation in [-1, 1], or {@code Double.NaN} if undefined
	 * @throws NullPointerException      if either collection is null
	 * @throws DimensionMismatchException if collections differ in size
	 * @throws IllegalArgumentException  if {@code minimumSize} is below
	 *                                    {@link #MIN_CORRELATION_SAMPLE_SIZE}
	 */
	public static double compute(Collection<? extends Number> values1, Collection<? extends Number> values2,
			int minimumSize) {
		validateMinimumSize(minimumSize);
		int n = validateSameSize(values1, values2);
		if (n < minimumSize)
			return Double.NaN;

		return compute(toArray(values1), toArray(values2));
	}

	/**
	 * Computes a correlation selected by the {@code pearson} and {@code spearman}
	 * flags. If both flags are {@code true} (or both {@code false}), the average of
	 * Pearson and Spearman is returned. If only one flag is {@code true}, that
	 * measure alone is returned.
	 *
	 * @param values1     first collection; must not be null
	 * @param values2     second collection; must not be null, must equal values1 in
	 *                    size
	 * @param pearson     include Pearson correlation
	 * @param spearman    include Spearman correlation
	 * @param minimumSize minimum number of elements required; must be
	 *                    &ge; {@link #MIN_CORRELATION_SAMPLE_SIZE}
	 * @return correlation in [-1, 1], or {@code Double.NaN} if undefined
	 * @throws NullPointerException      if either collection is null
	 * @throws DimensionMismatchException if collections differ in size
	 * @throws IllegalArgumentException  if {@code minimumSize} is below
	 *                                    {@link #MIN_CORRELATION_SAMPLE_SIZE}
	 */
	public static double compute(Collection<? extends Number> values1, Collection<? extends Number> values2,
			boolean pearson, boolean spearman, int minimumSize) {
		validateMinimumSize(minimumSize);
		int n = validateSameSize(values1, values2);
		if (n < minimumSize)
			return Double.NaN;

		double[] a1 = toArray(values1);
		double[] a2 = toArray(values2);

		if (pearson && !spearman)
			return pearson(a1, a2);
		if (!pearson && spearman)
			return spearman(a1, a2);
		return compute(a1, a2);
	}

	/**
	 * Computes the Pearson correlation for two collections of equal length.
	 *
	 * @param values1 first collection; must not be null
	 * @param values2 second collection; must not be null, must equal values1 in
	 *                size
	 * @return Pearson correlation in [-1, 1], or {@code Double.NaN} if undefined
	 * @throws NullPointerException      if either collection is null
	 * @throws DimensionMismatchException if collections differ in size
	 */
	public static double pearson(Collection<? extends Number> values1, Collection<? extends Number> values2) {
		int n = validateSameSize(values1, values2);
		if (n < 3)
			return Double.NaN;

		return pearson(toArray(values1), toArray(values2));
	}

	/**
	 * Computes the Spearman correlation for two collections of equal length.
	 *
	 * @param values1 first collection; must not be null
	 * @param values2 second collection; must not be null, must equal values1 in
	 *                size
	 * @return Spearman correlation in [-1, 1], or {@code Double.NaN} if undefined
	 * @throws NullPointerException      if either collection is null
	 * @throws DimensionMismatchException if collections differ in size
	 */
	public static double spearman(Collection<? extends Number> values1, Collection<? extends Number> values2) {
		int n = validateSameSize(values1, values2);
		if (n < 3)
			return Double.NaN;

		return spearman(toArray(values1), toArray(values2));
	}

	// -----------------------------------------------------------------------
	// Array-based public API -- preferred when arrays are already available
	// -----------------------------------------------------------------------

	/**
	 * Computes the average of Pearson and Spearman correlations for two arrays.
	 * Preferred over the collection overload when arrays are already available.
	 *
	 * @param a1 first array; must equal a2 in length
	 * @param a2 second array; must equal a1 in length
	 * @return average correlation in [-1, 1], or {@code Double.NaN} if either
	 *         array is null or the result is undefined
	 * @throws DimensionMismatchException if arrays differ in length
	 */
	public static double compute(double[] a1, double[] a2) {
		if (a1 == null || a2 == null)
			return Double.NaN;

		validateSameLength(a1, a2);
		if (a1.length < 3)
			return Double.NaN;

		double p = pearson(a1, a2);
		double s = spearman(a1, a2);

		if (!Double.isNaN(p) && Double.isNaN(s))
			return p;
		if (Double.isNaN(p) && !Double.isNaN(s))
			return s;
		if (Double.isNaN(p))
			return Double.NaN;
		return (p + s) * 0.5;
	}

	/**
	 * Computes the Pearson correlation for two arrays of equal length.
	 *
	 * @param a1 first array; must equal a2 in length
	 * @param a2 second array; must equal a1 in length
	 * @return Pearson correlation in [-1, 1], or {@code Double.NaN} if either
	 *         array is null or the result is undefined
	 * @throws DimensionMismatchException if arrays differ in length
	 */
	public static double pearson(double[] a1, double[] a2) {
		if (a1 == null || a2 == null)
			return Double.NaN;

		validateSameLength(a1, a2);

		if (a1.length < 3)
			return Double.NaN;

		return new PearsonsCorrelation().correlation(a1, a2);
	}

	/**
	 * Computes the Spearman correlation for two arrays of equal length.
	 *
	 * @param a1 first array; must equal a2 in length
	 * @param a2 second array; must equal a1 in length
	 * @return Spearman correlation in [-1, 1], or {@code Double.NaN} if either
	 *         array is null or the result is undefined
	 * @throws DimensionMismatchException if arrays differ in length
	 */
	public static double spearman(double[] a1, double[] a2) {
		if (a1 == null || a2 == null)
			return Double.NaN;

		validateSameLength(a1, a2);

		if (a1.length < 3)
			return Double.NaN;

		return new SpearmansCorrelation().correlation(a1, a2);
	}

	// -----------------------------------------------------------------------
	// Validation / conversion
	// -----------------------------------------------------------------------

	private static double[] toArray(Collection<? extends Number> values) {
		double[] array = new double[values.size()];
		int i = 0;
		for (Number n : values)
			array[i++] = n.doubleValue();
		return array;
	}

	/**
	 * Validates that {@code minimumSize} is at least
	 * {@link #MIN_CORRELATION_SAMPLE_SIZE}.
	 *
	 * @throws IllegalArgumentException if {@code minimumSize} is smaller
	 */
	private static void validateMinimumSize(int minimumSize) {
		if (minimumSize < MIN_CORRELATION_SAMPLE_SIZE)
			throw new IllegalArgumentException("Correlations: minimumSize must be >= " + MIN_CORRELATION_SAMPLE_SIZE
					+ " (was " + minimumSize + ")");
	}

	/**
	 * Validates that both collections are non-null and equal in size.
	 *
	 * @return the common size
	 * @throws NullPointerException      if either collection is null
	 * @throws DimensionMismatchException if sizes differ
	 */
	private static int validateSameSize(Collection<? extends Number> values1, Collection<? extends Number> values2) {
		Objects.requireNonNull(values1, "values1 must not be null");
		Objects.requireNonNull(values2, "values2 must not be null");

		int n1 = values1.size();
		int n2 = values2.size();
		if (n1 != n2)
			throw new DimensionMismatchException(n1, n2);
		return n1;
	}

	/**
	 * Validates that both arrays are equal in length. Callers are expected to
	 * have already handled the null case (return {@code Double.NaN}), matching
	 * {@link PearsonCorrelation}/{@link SpearmanCorrelation}.
	 *
	 * @throws DimensionMismatchException if lengths differ
	 */
	private static void validateSameLength(double[] a1, double[] a2) {
		if (a1.length != a2.length)
			throw new DimensionMismatchException(a1.length, a2.length);
	}
}
