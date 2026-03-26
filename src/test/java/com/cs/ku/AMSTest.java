package com.cs.ku;

import com.cs.ku.ams.AMSEstimate;
import com.cs.ku.ams.AMSExact;
import org.junit.jupiter.api.Test;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class AMSTest {

    private static final long RANDOM_SEED = 12345L;
    private static final int DATASET_SIZE = 100_000;
    private static final int NUM_SAMPLE = 100;

    private static final DecimalFormat formatter = new DecimalFormat();

    @Test
    void runAMSEstimate() {
        System.out.println("=== AMS Algorithm ===");

        // 1. Generate Dataset
        var dataSet = generateDataset();
        System.out.println("Number of samples: " + NUM_SAMPLE);

        // 2. Initialize class
        var ams = new AMSEstimate(RANDOM_SEED);

        // 3. Estimate F2
        var f2 = ams.estimateSecondMoment(dataSet, NUM_SAMPLE);
        System.out.println("Estimated F2: " + formatter.format(f2));
    }

    @Test
    void runAMSExact() {
        System.out.println("=== Deterministic Solution ===");

        // 1. Generate Dataset
        var dataSet = generateDataset();

        // 2. Initialize class
        var ams = new AMSExact();

        // 3. Calc F2
        var f2 = ams.exactSecondMoment(dataSet);
        System.out.println("Exact F2: " + formatter.format(f2));
    }

    private List<String> generateDataset() {
        List<String> dataset = new ArrayList<>();
        Random random = new Random(RANDOM_SEED);
        for (int i = 0; i < DATASET_SIZE; i++) {
            char randomChar = (char) ('a' + random.nextInt(26));
            dataset.add(String.valueOf(randomChar));
        }

        System.out.println("Generated dataset with size: " + dataset.size());
        return dataset;
    }

}
