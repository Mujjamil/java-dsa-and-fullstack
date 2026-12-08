package com.javafullstack;

import java.util.Arrays;

public class MissingNumber {
    public static void main(String[] args){
        int[] arr = {1,2,3,5};
        int arr1 = missingNumber(arr);
        System.out.println(arr1);
    }
    public static int missingNumber(int[] nums){
        int n = nums.length + 1;
        long expectedSum = (long) n * (n + 1L) / 2;
        long actualSum = 0;

        for(int num : nums){
            actualSum += num;
        }
        return (int)(expectedSum - actualSum);
    }
}

//The array contains n distinct numbers from a range of n + 1 values.
// I calculate the sum of the full range and subtract the sum of the array.
// Since exactly one value is missing, the difference is that value. The solution takes O(n) time and O(1) extra space.”
