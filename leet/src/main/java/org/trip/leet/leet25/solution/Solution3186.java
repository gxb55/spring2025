package org.trip.leet.leet25.solution;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Solution3186 {
    public static void main(String[] args) {
        int[] arr = {31,76,37,35,25,18,59,57,75,82,69,41,9,53,24,54,54,17,45,46,45,27,39,17,29,56,37,57,29,32,28,74};

        long l = maximumTotalDamage(arr);
        System.out.printf("%d", l);
    }

    public static long maximumTotalDamage(int[] power) {
        Arrays.sort(power);

        Map<Integer, Integer> map = new TreeMap<>();

        for (int i : power) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        int[] arr = new int[map.size()];
        int q = 0;
        for (Map.Entry<Integer, Integer> integerIntegerEntry : map.entrySet()) {
            arr[q++] = integerIntegerEntry.getKey();
        }
        long[] dp = new long[map.size()];
        // 铺低数据
        dp[0] = (long) arr[0] * map.get(arr[0]);
        for (int i = 1; i < dp.length; i++) {
            int cur = arr[i];
            // 上一个离的最近的一个数字是多少
            int lastIndex = i;
            while (cur - arr[lastIndex] <= 2) {
                lastIndex--;
                if(lastIndex<0){
                    break;
                }
            }
            dp[i] = Math.max(dp[i - 1], ((long) cur * map.get(cur)) + (lastIndex < 0 ? 0 : dp[lastIndex]));
        }

        return dp[dp.length - 1];
    }
}
