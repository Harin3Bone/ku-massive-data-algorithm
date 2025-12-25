package com.cs.ku;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RandomizeAlgTest {

    private final RandomizeAlg randomizeAlg = new RandomizeAlg();

    @ParameterizedTest
    @CsvSource({
            "10",
            "50",
            "100",
            "500",
            "1000"
    })
    void testFairCoinToss(int n) {
        randomizeAlg.fairCoinToss(n, 1000);
    }

}
