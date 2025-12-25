package com.cs.ku;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Random;

public class RandomizeAlg {

    private final Logger log = LoggerFactory.getLogger(RandomizeAlg.class);
    private final Random random = new Random();

    /**
     * Fair coin toss algorithm
     *
     * @param n number of independent copies
     */
    public void fairCoinToss(int n, int repeat) {
        // 1. Define the empirical probability of fair coin
        final double empiricalProbability = 0.5;

        // 2. Fixed epsilon
        final double epsilon = 0.1;

        // 3. Simulate a fair coin toss and measure concentration
        double concentration = measureConcentration(n, repeat, empiricalProbability, epsilon);
        log.info("A fair coin toss with n = {}, Concentration: {}", n, concentration);
    }

    private double measureConcentration(int n, int repeat, double empiricalProbability, double epsilon) {
        int count = 0;

        // 1. rub the simulation at repeat times
        for (int i = 1; i <= repeat; i++) {
            // 2. Simulate n independent trials
            double xN = simulateIndependentTrials(n);

            // 3. Check if |Xn - p| >= epsilon
            if (Math.abs(xN - empiricalProbability) >= epsilon) {
                count++;
            }
        }

        return (double) count / repeat;
    }

    private double simulateIndependentTrials(int n) {
        int sum = 0;

        // 1. Simulate n independent trials
        for (int i = 0; i < n; i++) {
            // 2. Generate a random number between 0 and 1
            sum += random.nextInt(2);
        }

        // 3. Xn = Sn / n
        return (double) sum / n;
    }
}
