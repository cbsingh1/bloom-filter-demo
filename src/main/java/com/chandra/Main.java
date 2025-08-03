package com.chandra;

import com.google.common.hash.Funnels;
import com.google.common.hash.BloomFilter;

import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
       // testCustomBloomFilter();
        testGuavaBloomFilter();
    }

    private static void testGuavaBloomFilter() {
        BloomFilter<String> bloomFilter = BloomFilter.create(Funnels.stringFunnel(StandardCharsets.UTF_8), 1000);

        // Add elements
        bloomFilter.put("apple");
        bloomFilter.put("banana");
        bloomFilter.put("cherry");

        // Check for presence
        System.out.println("apple? " + bloomFilter.mightContain("apple"));     // true
        System.out.println("banana? " + bloomFilter.mightContain("banana"));   // true
        System.out.println("grape? " + bloomFilter.mightContain("grape"));     // false (most likely)
        System.out.println("cherry? " + bloomFilter.mightContain("cherry"));   // true
        System.out.println("kiwi? " + bloomFilter.mightContain("kiwi"));       // false (or maybe true if false positive)
    }

    private static void testCustomBloomFilter() {
        CustomBloomFilter bloom = new CustomBloomFilter(1000, 3); // 1000-bit array, 3 hash functions

        // Add some items
        String[] itemsToAdd = {"apple", "banana", "cherry", "date", "elderberry"};
        for (String item : itemsToAdd) {
            bloom.add(item);
        }

        // Test for presence
        String[] testItems = {"apple", "banana", "fig", "grape", "cherry", "kiwi"};

        for (String item : testItems) {
            boolean mightExist = bloom.mightContain(item);
            System.out.println(item + " might be in set? " + mightExist);
        }
    }
}
