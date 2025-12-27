import java.io.*;
import java.util.*;

public class TargetSumSubsets {

    public static void main(String[] args) throws Exception {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scn.nextInt();
        }
        int tar = scn.nextInt();
        
        // Start recursion from index 0, with an empty set and 0 sum
        printTargetSumSubsets(arr, 0, "", 0, tar);
    }

    // set is the string that stores the elements included so far
    // sos (sum of subset) is the running total
    // tar is the target value we are looking for
    public static void printTargetSumSubsets(int[] arr, int idx, String set, int sos, int tar) {
        
        // Base Case: If we have processed all elements
        if (idx == arr.length) {
            if (sos == tar) {
                System.out.println(set + ".");
            }
            return;
        }

        // Optimization (Pruning): If current sum already exceeds target, no need to go deeper
        // Note: Use this only if numbers are positive
        if (sos > tar) {
            return;
        }

        // Choice 1: Include the current element
        printTargetSumSubsets(arr, idx + 1, set + arr[idx] + ", ", sos + arr[idx], tar);

        // Choice 2: Exclude the current element
        printTargetSumSubsets(arr, idx + 1, set, sos, tar);
    }
}