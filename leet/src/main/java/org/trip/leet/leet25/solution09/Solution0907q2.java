package org.trip.leet.leet25.solution09;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Solution0907q2 {
    public static void main(String[] args) {
        String s = "a";
        int i = minOperations(s);
        System.out.println(i);
    }

    public static int minOperations(String s) {
        char[] charArray = s.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        for (char c : charArray) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        List<Map.Entry<Character, Integer>> collect = map.entrySet()
                .stream().sorted((x, y) -> x.getKey().compareTo(y.getKey()))
                .collect(Collectors.toList());
        int count = 0;
        for (int i = 0; i < collect.size(); i++) {
            Map.Entry<Character, Integer> entry = collect.get(i);
            Character key = entry.getKey();
            if (key == 'a') {
                continue;
            }
            if (i == collect.size() - 1) {
                int v = 'z' - key;
                count = count + v + 1;
                continue;
            }
            Character key1 = entry.getKey();
            if (i < collect.size() - 1) {
                Map.Entry<Character, Integer> characterIntegerEntry = collect.get(i + 1);
                Character key2 = characterIntegerEntry.getKey();
                count = count + key2 - key1;
            }
        }
        return count;
    }
}
