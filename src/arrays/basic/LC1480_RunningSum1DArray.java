package arrays.basic;

/*
Statement:Given an array nums. We define a running sum of an array as
runningSum[i] = sum(nums[0]…nums[i]).

Return the running sum of nums.

Input: nums = [1,2,3,4]
Output: [1,3,6,10]
Explanation: Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].
 */
public class LC1480_RunningSum1DArray {

    public static void main(String[] args) {

        int[] arr = {1,2,3,4};

        runningSumSolution(arr);
    }

    private static void runningSumSolution(int[] arr) {
        int len = arr.length;
        int[] sol = new int[len];

        sol[0] = arr[0];

        for(int i=1; i<len; i++) {
            sol[i] = sol[i-1] + arr[i];
        }

        System.out.println("The Solution is: " + java.util.Arrays.toString(sol));
    }
}
