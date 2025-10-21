package org.example.A_leetCode;

public class LeetCode1 {
    // 需求：给你一个 非严格递增排列 的数组 nums ，请你 原地 删除重复出现的元素，使每个元素 只出现一次 ，返回删除后数组的新长度。
    // 非严格递增的有序数组，也就是重复元素一定相邻，要求原地删除重复元素，使每个元素只出现一次，返回新数组的长度
    // 用双指针实现，一个指针遍历整个数组，另一个指针指向当前唯一元素的最后一个位置
    public int removeDuplicates(int[] nums) {
        // 如果数组为空或长度为0，直接返回0
        if (nums == null || nums.length == 0) {
            return 0;
        }
        // 初始化指针k=0，因为第一个元素一定是唯一的，k指向当前唯一元素的最后一个位置
        int k = 0; // 指向当前唯一元素的最后一个位置
        for (int i = 1; i < nums.length; i++) {
            // 如果nums[i] != nums[k]，说明nums[i]是一个新的唯一元素，将其放到nums[k+1]的位置
            if (nums[i] != nums[k]) {
                k++;
                nums[k] = nums[i];
            }
        }
        return k + 1; // 返回唯一元素的个数
    }

}


