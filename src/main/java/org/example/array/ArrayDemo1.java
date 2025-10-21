package org.example.array;

import java.util.Scanner;

public class ArrayDemo1 {
    public static void main(String[] args) {
        // 认识动态初始化数组
        imputScore();
    }

    // 请帮我开发一个随机点名的方法，假设有15名学生
    // 方法的参数是一个数组，数组中存放了15名学生的姓名
    // 方法的返回值是一个字符串，字符串中存放了随机点名的学生姓名
    public static void imputScore() {
        // 1.定义一个数组，存储8名学生的成绩
        // 动态初始化数组，只确定数组的类型和长度，不指定数组的元素
        double[] scores = new double[8];

        // 2.录入8名学生的成绩，存入到数组中
        // 遍历数组，给数组中的元素赋值
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < scores.length; i++) {
            // 请输入学生的成绩
            System.out.println("请输入第" + (i + 1) + "个学生的成绩：");
            // 接收键盘录入的成绩
            scores[i] = scanner.nextDouble();

        }
        // 3.遍历数组。统计总分，平均分，最高分和最低分
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            double score = scores[i];
            sum += score;
        }
        System.out.println("总分：" + sum);
        System.out.println("平均分：" + sum / scores.length);
        // 用数组第一个数据作为参照物
        double max = scores[0];
        double min = scores[0];
        for (int i = 1; i < scores.length; i++) {
            // 获取当前遍历到的元素
            double score = scores[i];
            if ((score > max)){
                max = score;
            } else if (score < min) {
                min = score;
            }
        }
        System.out.println("最高分：" + max);
        System.out.println("最低分：" + min);
    }
}
