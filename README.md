# statistics

A small Java library of statistical helpers and thin wrappers around
[Apache Commons Math](https://commons.apache.org/proper/commons-math/).

Maven coordinates: `com.github.tknudsen:statistics:0.1.0-SNAPSHOT`

## Packages

### `com.github.TKnudsen.statistics.statistics`

Statistic / measure helpers:

| Class | Purpose |
| --- | --- |
| `ChiSquare` | chi-square statistic term and cumulative distribution |
| `PearsonCorrelation` | Pearson product-moment correlation |
| `SpearmanCorrelation` | Spearman's rank correlation |
| `Correlations` | blended Pearson/Spearman with NaN fallback and minimum-sample gating |
| `Entropy` | Shannon entropy of a probability distribution |
| `GiniCoefficient` | Gini coefficient of a histogram |
| `KullbackLeiblerDivergence` | relative entropy between two distributions |
| `JensenShannonDivergence` | symmetric, smoothed divergence between two distributions |
| `SimpsonsIndex` | Simpson's index / index of diversity |

### `com.github.TKnudsen.statistics.hypothesisTests`

Thin wrappers exposing Apache Commons Math hypothesis tests through a
small, uniform API:

| Class | Test |
| --- | --- |
| `TTest` | one-sample, two-sample (equal-variance), Welch, and paired t-tests |
| `AnovaTest` | one-way ANOVA |
| `ChiSquareTest` | chi-square goodness-of-fit and independence |
| `KolmogorovSmirnovTest` | one-sample and two-sample Kolmogorov-Smirnov |
| `GTest` | G-test goodness-of-fit and two-dataset comparison |

Each wraps Apache Commons Math and exposes it through a small, uniform API.
