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

        // 2. Calculate F2: Sum(fi^2)
        long f2 = 0L;
        for (int freq : frequencyMap.values()) {
            f2 += (long) Math.pow(freq, 2);
        }

        return f2;
    }

}
