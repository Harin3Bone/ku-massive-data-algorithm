package com.cs.ku.ams;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AMSEstimate {

    private final Random random;

    public AMSEstimate(long randomSeed) {
        this.random = new Random(randomSeed);
    }

    public AMSEstimate() {
        this.random = new Random();
    }

    public BigDecimal estimateSecondMoment(List<String> inputStream, int numSamples) {
        int n = inputStream.size();
        if (n == 0) return BigDecimal.ZERO;

        List<BigDecimal> samples = new ArrayList<>();
        while (samples.size() < numSamples) {
            // 1. Choose data from input stream uniformly at random
            int randomIndex = random.nextInt(n);

            // 2. Count frequency of the sampled item from that point forward
            int count = 0;
            for (int i = randomIndex; i < n; i++) {
                if (inputStream.get(i).equals(inputStream.get(randomIndex))) {
                    count++;
                }
            }

            // 3. Estimate F2: n * (2 * count - 1)
            BigDecimal sample = BigDecimal.valueOf(n)
                    .multiply(BigDecimal.valueOf(2)
                            .multiply(BigDecimal.valueOf(count))
                            .subtract(BigDecimal.ONE)
                    );
            samples.add(sample);
        }

        // 4. Calculate average F2
        BigDecimal estimate = BigDecimal.ZERO;
        for (var sample : samples) {
            estimate = estimate.add(sample);
        }
        return estimate.divide(BigDecimal.valueOf(numSamples), 2, RoundingMode.HALF_UP);
    }

}
