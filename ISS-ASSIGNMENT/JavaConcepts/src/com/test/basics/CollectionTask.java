package com.test.basics;
import java.util.*;

public class CollectionTask {
    public static void main(String[] args) {
        // 7. List (Ordered, allows duplicates)
        List<String> list = new ArrayList<>();
        list.add("Zara");
        list.add("Alice");
        
        // 7.1 Sorting (using Comparable/Comparator hint)
        Collections.sort(list); // Sorts alphabetically
        System.out.println("Sorted List: " + list);

        // 7. Set (Unique elements only)
        Set<Integer> set = new HashSet<>();
        set.add(101);
        set.add(101); // Duplicate will be ignored

        // 7. Map (Key-Value pairs)
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "First Student");
    }
}