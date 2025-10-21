package org.example.A_leetCode;

public class LeetCode3 {
    // 需求：判断回文数
    // 回文数是指正序（从左向右）和倒序（从右向左）读都是一样的整数。例如，121 是回文，而 123 不是。
    // 用java中的reverse方法实现
    public boolean isPalindrome(int x) {
        if (x < 0) return false;

        if (x == 0) return true;

        String nums = String.valueOf(x); // 将整数转换为字符串
        StringBuilder stringBuilder = new StringBuilder(nums); // 创建一个StringBuilder对象
        String reverse_num = stringBuilder.reverse().toString(); // 反转字符串

        if (nums.equals(reverse_num)){
            return true;
        }

        return false;

    }

}


