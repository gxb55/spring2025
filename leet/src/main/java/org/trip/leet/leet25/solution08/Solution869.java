package org.trip.leet.leet25.solution08;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Solution869 {
    public static void main(String[] args) {
        boolean b = reorderedPowerOf21(1);
        System.out.println(b);
    }

    public static boolean reorderedPowerOf21(int n) {
        String s = String.valueOf(n);
        char[] charArray = s.toCharArray();
        Arrays.sort(charArray);
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < charArray.length; i++) {
            sb.append(charArray[i]);
        }
        String cur1 = sb.toString();
        int cur = 1;
        while (String.valueOf(cur).length() <= s.length()) {

            if (String.valueOf(cur).length() == s.length()) {
                char[] charArray1 = String.valueOf(cur).toCharArray();
                Arrays.sort(charArray1);
                StringBuffer sb1 = new StringBuffer();
                for (int i = 0; i < charArray1.length; i++) {
                    sb1.append(charArray1[i]);
                }
                if (sb1.toString().equals(cur1)) {
                    return true;
                }
            }
            cur = cur * 2;
        }
        return false;
    }

    public static boolean reorderedPowerOf2(int n) {
        String s = String.valueOf(n);
        List<Integer> li = new ArrayList<>();
        List<Character> temp = new LinkedList<>();
        Boolean[] arr = new Boolean[s.length()];
        Arrays.fill(arr, false);
        process(0, temp, li, s, arr);
        Integer i = li.stream().max((x, y) -> x.compareTo(y)).get();
        for (Integer integer : li) {
            //  System.out.println(integer);
        }
        int cur = 1;
        while (cur <= i) {
            if (li.contains(cur)) {
                return true;
            }
            cur = cur * 2;
        }
        return false;
    }

    private static void process(int i, List<Character> temp, List<Integer> li, String s, Boolean[] arr) {
        if (temp.size() == s.length()) {
            StringBuilder stringBuffer = new StringBuilder();
            temp.forEach(stringBuffer::append);
            li.add(Integer.valueOf(stringBuffer.toString()));
            return;
        }
        for (int j = 0; j < s.length(); j++) {
            if (s.charAt(j) == '0' && temp.isEmpty()) {
                continue;
            }
            if (arr[j]) {
                continue;
            }
            temp.addLast(s.charAt(j));
            arr[j] = true;
            process(j + 1, temp, li, s, arr);
            temp.removeLast();
            arr[j] = false;
        }
    }
}
