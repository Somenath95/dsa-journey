package arrays.basic;

import java.util.Arrays;
import java.util.Objects;

public class LC1470_ShuffleTheArray {

    //Leetcode #1470

    /*
    Input: nums = [2,5,1,3,4,7], n = 3
    Output: [2,3,5,4,1,7]
    Explanation: Since x1=2, x2=5, x3=1, y1=3, y2=4, y3=7
    then the answer is [2,3,5,4,1,7].
     */

    public static void main(String[] args) {
        int[] arr = {2,5,1,3,4,7};
        int n = 3;

        shuffleSolution(arr, n);
    }

    public static void shuffleSolution(int[] arr, int n) {
        if (Objects.isNull(arr) || arr.length<=1 || n<1)
            System.out.print("-1");

        int[] sol = new int[arr.length];
        int solInd = 0;

        for(int i=0; i<n; i++) {
            sol[solInd++] = arr[i];
            sol[solInd++] = arr[i+n];
        }

        System.out.println("The Solution is: " + Arrays.toString(sol));
    }
}
