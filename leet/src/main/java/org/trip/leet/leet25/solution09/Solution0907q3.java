package org.trip.leet.leet25.solution09;

import java.util.ArrayDeque;
import java.util.Deque;

public class Solution0907q3 {
    public static void main(String[] args) {
        int[] arr = {5,1,2,3,4};
        long l = bowlSubarrays1(arr);
        System.out.printf("%d", l);
    }

    /**
     * [2,5,3,1,4]©leetcode
     * @param nums
     * @return
     */
    public static long bowlSubarrays(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i < nums.length - 1 && nums[i + 1] >= nums[i]) {
                continue;
            }
            int leftMax = nums[i];
            int j = i + 1;
            int max = 0;
            int maxIndex = 0;
            while (j < nums.length) {
                if ((j - i + 1) >= 3 && leftMax > max && nums[j] > max) {
                    count++;
                    break;
                }
                if (leftMax < nums[j]) {
                    break;
                }
                if (max > leftMax) {
                    break;
                }
                if (nums[j] > max) {
                    max = nums[j];
                    maxIndex = j;
                }
                j++;
            }
          //  i = maxIndex;
        }
        return count;
    }

    // 单调栈的应用
    public static long bowlSubarrays1(int[] nums) {
        int n = nums.length;
        Deque<Integer> st = new ArrayDeque<>();
        long ans = 0;
        for (int i = 0; i < n; i ++) {
            int x = nums[i];
            while (!st.isEmpty() && x >= nums[st.peek()]) {
                int j = st.poll();
                if (i - j + 1 >= 3) {
                    ans ++;
                }
            }
            st.push(i);
        }
        st.clear();
// 从右到左遍历
        for (int i = n - 1;i >= 0; i --) {
            int x = nums[i];
            while(!st.isEmpty() && x > nums[st.peek()]) {
                int j = st.poll();
                if (j - i + 1 >= 3) {
                    ans ++;
                }
            }
            st.push(i);
        }
        return ans;
    }
}