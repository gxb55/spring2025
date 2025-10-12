package org.trip.leet.leet25.solution09;

import java.util.Arrays;

public class Solution1304 {
    public static void main(String[] args) {
        int[] ints = sumZero(2);
        System.out.println(Arrays.toString(ints));
    }

    public static int[] sumZero(int n) {

        int[] arr = new int[n];
        int sum = 0;
        for (int i = 0; i < n - 1; i++) {
            arr[i] = i+1;
            sum += i+1;
        }
        arr[arr.length - 1] = -sum;
        return arr;
    }
}
