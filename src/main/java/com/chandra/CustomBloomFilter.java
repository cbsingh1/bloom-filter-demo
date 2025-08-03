package com.chandra;

import java.util.BitSet;
import java.util.Objects;

public class CustomBloomFilter {
    private BitSet bitArray;
    private int size;
    private int hashCount;

    public CustomBloomFilter(int size, int hashCount) {
        if (size <= 0 || hashCount <= 0) {
            throw new IllegalArgumentException("Bit array size and hash count must be positive.");
        }
        this.size = size;
        this.hashCount = hashCount;
        this.bitArray = new BitSet(size);
    }

    public void add(String item){
        Objects.requireNonNull(item, "Item must not be null");
        for (int i = 0; i < hashCount; i++) {
            int hash = computeHash(item, i);
            int index = Math.abs(hash % size);
            bitArray.set(index);
        }
    }

    public boolean mightContain(String item){
        Objects.requireNonNull(item, "Item must not be null");
        for (int i = 0; i < hashCount; i++) {
            int hash = computeHash(item, i);
            int index = Math.abs(hash % size);
            if(!bitArray.get(index)){
                return false;
            }
        }
        return true;
    }

    private int computeHash(String item, int seed) {
        int result = 0;
        for (char c : item.toCharArray()) {
            result = result * 31 + c + seed;
        }
        return result;
    }
}
