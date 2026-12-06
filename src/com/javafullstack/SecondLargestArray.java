package com.javafullstack;

import java.util.Arrays;

public class SecondLargestArray {
    public static void main(String[] args){
        int[] arr = {1,3,4,9,8,7};
        int[] arr1 = secondLargest(arr);
        System.out.println(Arrays.toString(arr1));
    }
    static int[] secondLargest(int[] nums){
        long largest = Long.MIN_VALUE;
        long secondLargest = Long.MIN_VALUE;

        for(int num : nums){
            if(num > largest){
                secondLargest = largest;
                largest = num;
            } else if (num < largest && num > secondLargest) {
                secondLargest = num;
            }
        }
        if(secondLargest == Long.MIN_VALUE){
            throw new IllegalArgumentException("Expected atleast two values");
        }
        return new int[]{(int)largest , (int)secondLargest};
    }
}
//“I keep the two largest distinct values seen so far. When I find a new maximum, the old maximum becomes the second-largest. Otherwise, I update the second-largest only if the current value falls between the two. This takes O(n) time and O(1) extra space.”

