package com.javafullstack;

import java.util.Arrays;

public class TwoSum {
    public static void main(String [] args){
        int[] arr = {1,2,3,4,5};
        int[] result = twoSumBruteForce(arr,8);
        System.out.println(Arrays.toString(result));
    }
    static int[] twoSumBruteForce(int[] nums , int target){
        for(int i = 0 ; i < nums.length ; i++){
            for(int j = i+1 ; j < nums.length ; j++){
                if(nums[i] + nums[j] == target){
                    return new int[]{i,j};
                }
            }
        }
        throw new IllegalArgumentException("No pair adds up to the target");
    }
}
