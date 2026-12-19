
package com.ashish;

import java.util.HashMap;
import java.util.Map;

public class ElementFrequency {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 1, 2, 5};

        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int num : arr) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        System.out.println("Element Frequencies:");

        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " occurs "
                    + entry.getValue() + " times");
        }
    }
}
