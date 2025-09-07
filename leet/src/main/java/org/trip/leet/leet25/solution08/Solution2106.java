package org.trip.leet.leet25.solution08;

import java.util.Arrays;

public class Solution2106 {
    public static void main(String[] args) {
        int[][] fruits = {{2, 8}, {6, 3}, {8, 6}};
        int startPos = 5, k = 4;
        int i = maxTotalFruits(fruits, startPos, k);
        System.out.printf("%d\n", i);
    }

    public static int maxTotalFruits(int[][] fruits, int startPos, int k) {
        int[] fruit = fruits[fruits.length - 1];
        int i = fruit[0];
        int[] arr = new int[i + 1];
        Arrays.fill(arr, 0);
        for (int[] v : fruits) {
            arr[v[0]] = v[1];
        }
        // 全要右边的
        int allRight = 0;
        int j1 = startPos;
        for (; j1 < arr.length; j1++) {
            if ((j1 - startPos) > k) {
                break;
            }
            allRight = allRight + arr[j1];
        }
        int max = 0;
        int right = j1;
        int left = startPos;
        int curSum = allRight;
        // 从右边到左边
        while (left >= 0) {
            int count = 0;
            for (int j = right; j >= 0; j--, right--) {
                if ((arr[j]) > 0) {
                    curSum -= arr[j];
                    break;
                }
                count++;
            }
            while (count > 0) {
                count -= 2;
                left--;
                curSum += arr[left];
            }
            max = Math.max(curSum, allRight);
            max = Math.max(max, curSum);
        }
        int v = getAllLeft(arr, startPos, k);
        max = Math.max(max, v);
        return max;
    }

    private static int getAllLeft(int[] arr, int startPos, int k) {
        // 全要右边的
        int allRight = 0;
        int j1 = startPos;
        for (; j1 >= 0; j1--) {
            if ((startPos - j1) > k) {
                break;
            }
            allRight = allRight + arr[j1];
        }

        int max = 0;
        int right = startPos;
        int left = j1;
        int curSum = allRight;
        // 从右边到左边
        while (right < arr.length) {
            int count = 0;
            for (int j = left; j < left + k; j++, left++) {
                if ((arr[j]) > 0) {
                    curSum -= arr[j];
                    break;
                }
                count++;
            }
            while (count > 0) {
                count -= 2;
                right++;
                curSum += arr[right];
            }
            max = Math.max(curSum, allRight);
            max = Math.max(max, curSum);
        }
        return max;
    }

}
