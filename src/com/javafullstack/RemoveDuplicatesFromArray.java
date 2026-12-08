package com.javafullstack;

import java.lang.reflect.Array;
import java.util.*;

public class RemoveDuplicatesFromArray {
    public static void main(String[] args){
        int[] arr = {2,2,3,3,4,5,6,7,7};
        int[] arr1 = removeDuplicatesss(arr);




    }
        static public int removeDuplicates(int[] nums) {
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

    static int[] removeDuplicatesss(int[] nums) {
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
