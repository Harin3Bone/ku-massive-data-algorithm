package com.cs.ku.ams;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AMSExact {

    public long exactSecondMoment(List<String> inputStream) {
        // 1. Count frequency of each element
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String input : inputStream) {
            frequencyMap.merge(input, 1, Integer::sum);
        }

        // 2. Calculate F2: Sum(fi^2) — accumulated as long, no BigDecimal overhead in loop
        // Max value: if all 1M elements are same → 1M^2 = 10^12, fits in long (max ~9.2*10^18)
        long f2 = 0L;
        for (int freq : frequencyMap.values()) {
            f2 += (long) Math.pow(freq, 2);
        }

        // BigDecimal created only once at the end
        return f2;
    }

}
