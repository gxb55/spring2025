package org.trip.leet.leet25.solution;

public class Solution2320 {
    public static void main(String[] args) {

    }

    public int countHousePlacements(int n) {
        long[] dp = new long[n + 1];
        if (n == 1) {
            return 4;
        }
        if (n == 2) {
            return 9;
        }
        dp[1] = 2;
        dp[2] = 3;
        for (int i = 3; i < dp.length; i++) {
            dp[i] = dp[i - 1] % 1000000007 + dp[i - 2] % 1000000007;
        }
        return Math.toIntExact(dp[dp.length - 1] * dp[dp.length - 1] % 1000000007);
    }
}
