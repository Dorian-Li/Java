package org.example.A_leetCode;

public class LeetCode2 {
    // 需求：给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。
    public int[] twoSum(int[] nums, int target) {
        // 如果数组为空或长度为0，直接返回0
        if (nums == null || nums.length == 0) {
            return null;
        }

        // 1.使用循环嵌套实现遍历当前数组
        int[] index = new int[2]; // 使用数组存储索引
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                // 2.判断两个数值是否等于target
                // 若相等返回两个指针的索引，不相等则继续遍历
                if (nums[i] +nums[j] == target){
                    index[0] = i;
                    index[1] = j;
                    return new int[] {i,j};
                }
            }
        }return null;

    }
}
