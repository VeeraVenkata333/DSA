package org.example;

import java.util.*;

public class SubsetSumTarget {

    public static List<List<Integer>> findSubsets(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, int index, int target, int sum, List<Integer> current, List<List<Integer>> result) {
        if (sum == target) {
            result.add(new ArrayList<>(current));
        }

        if (index == nums.length) return;

        for (int i = index; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(nums, i + 1, target, sum + nums[i], current, result);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {2, 3, 5};
        int target1 = 8;
        System.out.println(findSubsets(nums1, target1));

        int[] nums2 = {1, 2, 3};
        int target2 = 3;
        System.out.println(findSubsets(nums2, target2));

        int[] nums3 = {0, 0, 0};
        int target3 = 0;
        System.out.println(findSubsets(nums3, target3));

        int[] nums4 = {-1, 2, -3, 4};
        int target4 = 1;
        System.out.println(findSubsets(nums4, target4));

        int[] nums5 = {2, 2, 2};
        int target5 = 4;
        System.out.println(findSubsets(nums5, target5));
    }
}

