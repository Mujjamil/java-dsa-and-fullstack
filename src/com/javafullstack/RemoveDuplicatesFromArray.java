package com.javafullstack;

import java.util.Arrays;
import java.util.Set;
import java.util.LinkedHashSet;

public class RemoveDuplicatesFromArray {

    public static void main(String[] args) {

        int[] arr = {2, 2, 3, 3, 4, 5, 6, 7, 7};

        // Approach 1: Two Pointer
        int[] arr1 = arr.clone();

        int k = removeDuplicates(arr1);

        System.out.println("Two Pointer: "
                + Arrays.toString(Arrays.copyOf(arr1, k)));

        // Approach 2: LinkedHashSet
        int[] arr2 = removeDuplicatesUsingSet(arr);

        System.out.println("LinkedHashSet: "
                + Arrays.toString(arr2));
    }

    // Approach 1: Two Pointer
    public static int removeDuplicates(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        int write = 1;

        for (int read = 1; read < nums.length; read++) {

            if (nums[read] != nums[write - 1]) {

                nums[write] = nums[read];
                write++;
            }
        }

        return write;
    }

    // Approach 2: LinkedHashSet
    public static int[] removeDuplicatesUsingSet(int[] nums) {

        Set<Integer> unique = new LinkedHashSet<>();

        for (int num : nums) {
            unique.add(num);
        }

        int[] result = new int[unique.size()];

        int index = 0;

        for (int num : unique) {
            result[index++] = num;
        }

        return result;
    }
}