package org.trip.leet.leet25.solution;

public class Solution2466 {


    public static void main(String[] args) {
        // int low = 3, high = 3, zero = 1, one = 1;
        int low = 200, high = 200, zero = 10, one = 1;
        int i = countGoodStrings(low, high, zero, one);
        System.out.println(i);
    }

    public static int countGoodStrings(int low, int high, int zero, int one) {
        long[] dp = new long[high + 1];
        if (zero == one) {
            dp[zero] = 2;
        } else {
            dp[Math.min(zero, one)] = 1;
        }
        dp[0] = 1;
        int sum = 0;
        for (int i = Math.min(one, zero) + 1; i < dp.length; i++) {
            long l = (((i - zero) < 0 ? 0 : dp[i - zero]) + ((i - one) < 0 ? 0 : dp[i - one]))%1000000007;
            dp[i] =  l;
        }
        for (int i = low; i <= high; i++) {
            sum += dp[i];
            sum %= 1000000007;
        }
        return sum;
    }
}