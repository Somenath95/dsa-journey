package arrays.basic;

/*
Statement: Given an integer array nums of length n,
you want to create an array ans of length 2n where
ans[i] == nums[i] and ans[i + n] == nums[i] for 0 <= i < n (0-indexed).

Specifically, ans is the concatenation of two nums arrays.

Return the array ans.
 */


import java.util.Arrays;
//LeetCode: 1929
public class LC1929_ConcatenationArray {

    public static void main(String[] args) {
        int[] arr = {1,2,1};

        solveConcateArrays(arr);
    }

    private static void solveConcateArrays(int[] arr) {
        int len = arr.length;
        int[] sol = new int[len*2];

        for(int i=0; i<len; i++) {
            sol[i] = arr[i];
            sol[i+len] = arr[i];
        }

        System.out.println("The Solution is: " + Arrays.toString(sol));
    }
}
