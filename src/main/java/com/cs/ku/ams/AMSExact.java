package com.cs.ku.ams;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AMSExact {

    public BigDecimal exactSecondMoment(List<String> inputStream) {
        // 1. Count frequency of each element
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String input : inputStream) {
            frequencyMap.put(input, frequencyMap.getOrDefault(input, 0) + 1);
        }

        // 2. Sum of squares: F2 = Sum(f_i^2)
        BigDecimal f2 = BigDecimal.ZERO;
        for (var freq : frequencyMap.values()) {
            var bigFrequency = BigDecimal.valueOf(freq);
            f2 = f2.add(bigFrequency.pow(2));
        }

        return f2;
    }

}
