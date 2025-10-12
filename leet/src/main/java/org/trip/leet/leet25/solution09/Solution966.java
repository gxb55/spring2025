package org.trip.leet.leet25.solution09;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution966 {
    public static void main(String[] args) {
        String[] wordlist = {"KiTe", "kite", "hare", "Hare"};
        String[] queries = {"keto","Kite"};
        String[] strings = spellchecker1(wordlist, queries);
        System.out.print(Arrays.toString(strings));
    }

    public static String[] spellchecker1(String[] wordlist, String[] queries) {
        Map<String, String> map1 = new HashMap<>();
        Map<String, String> map2 = new HashMap<>();
        Map<String, String> map3 = new HashMap<>();
        List<Character> list = Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U');
        for (String s : wordlist) {
            map1.put(s, s);
            map2.putIfAbsent(s.toLowerCase(), s);
            StringBuffer sb = new StringBuffer();
            for (char c : s.toCharArray()) {
                if (list.contains(c)) {
                    sb.append("1");
                } else {
                    sb.append(String.valueOf(c).toLowerCase());
                }
            }
            map3.putIfAbsent(sb.toString(), s);
        }

        String[] result = new String[queries.length];
        Arrays.fill(result, "");
        for (int i = 0; i < queries.length; i++) {
            if (map1.containsKey(queries[i])) {
                result[i] = map1.get(queries[i]);
                continue;
            }
            if (map2.containsKey(queries[i].toLowerCase())) {
                result[i] = map2.get(queries[i].toLowerCase());
                continue;
            }
            StringBuffer sb = new StringBuffer();
            for (char c : queries[i].toCharArray()) {
                if (list.contains(c)) {
                    sb.append("1");
                } else {
                    sb.append(String.valueOf(c).toLowerCase());
                }
            }
            if (map3.containsKey(sb.toString())) {
                result[i] = map3.get(sb.toString());
            }
        }
        return result;
    }

}
