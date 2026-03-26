package com.cs.ku.ams;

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

    public long estimateSecondMoment(List<String> inputStream, int numSamples) {
        int n = inputStream.size();
        if (n == 0) return 0L;

        long sumEstimate = 0L;
        for (int s = 0; s < numSamples; s++) {
            // 1. Choose data from input stream uniformly at random
            int randomIndex = random.nextInt(n);
            String targetItem = inputStream.get(randomIndex);

            // 2. Count frequency of the sampled item from that point forward
            int count = 0;
            for (int i = randomIndex; i < n; i++) {
                if (inputStream.get(i).equals(targetItem)) {
                    count++;
                }
            }

            // 3. Estimate F2: n * (2 * count - 1)
            sumEstimate += (long) n * (2L * count - 1);
        }

        // 4. Calculate average F2 — BigDecimal created only once here
        return sumEstimate / numSamples;
    }

}
