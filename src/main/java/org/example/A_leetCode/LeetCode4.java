package org.example.A_leetCode;

import java.util.Arrays;

public class LeetCode4 {
    // 测试代码
    public static void main(String[] args) {
        LeetCode4 solution = new LeetCode4();

        // 测试用例1：普通含零数组
        int[] test1 = {0, 0, 1, 0, 0, 1,0,1,0};
        solution.moveZeroes(test1);
        System.out.println("Test1结果: " + Arrays.toString(test1));
    }

    // 需求：给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
    // 在不复制数组的情况下原地对数组进行操作。
    // 用双指针实现
    public void moveZeroes(int[] nums) {
        if (nums == null || nums.length == 0){
            return;
        }
        if (nums.length == 1) {
            return;
        }

        // 定义一个指针指向当前位置
        // 遍历数组寻找第一个非0元素，并与下个元素交换位置
        int k = 0; // 指向当前位置
        // 遍历数组
        for (int i = k+1; i < nums.length; i++) {
            // 如果nums[k] == 0 && nums[i]!= 0，则交换nums[k]和nums[i]的位置
            if (nums[k] == 0 && nums[i]!= 0) {
                int temp = nums[k];
                nums[k] = nums[i];
                nums[i] = temp;
            }
            // 如果nums[k] == 0 && nums[i] == 0，则继续遍历数组，直到找到下一个非0元素，再做交换操作
            else if (nums[k] == 0 && nums[i] == 0) {
                continue;
            }
            k++;

        }
    }
}



