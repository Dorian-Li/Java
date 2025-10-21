package org.example.caseStudy;

import java.util.Scanner;

public class CaseStudyDemo1 {
    public static void main(String[] args) {
        healthCalculator();
    }

    // 需求： 开发一个健康计算器app，他可以接受用户的输入（如身高、性别、年龄），并计算用户的BMI和BMR
    // 1. 先让用户输入自己的个人信息：身高、体重、年龄、性别
    // 2. 计算BMI：BMI = 体重 / 身高的平方
    // 3. 计算BMR：
    // 3.1 男性：BMR = 66 + 13.7*体重 + 5*身高 - 6.8*年龄
    // 3.2 女性：BMR = 655 + 9.6*体重 + 1.8*身高 - 4.7*年龄
    public static void healthCalculator(){

        // 定义变量
        double weight;
        double length;
        int age;
        String sex;

        Scanner scanner = new Scanner(System.in); // 创建对象
        System.out.println("请输入你的身高（米）：");
        length = scanner.nextDouble();
        System.out.println("请输入你的体重（公斤）：");
        weight = scanner.nextDouble();
        System.out.println("请输入你的年龄：");
        age = scanner.nextInt();
        System.out.println("请输入你的性别（男/女）：");
        sex = scanner.next();

        double BMI = weight / (length * length); // 计算BMI
        double BMR_male = 66 + 13.7*weight + 5*length*100 - 6.8*age; // 男性BMR
        double BMR_female = 655 + 9.6*weight + 1.8*length*100 - 4.7*age; // 女性BMR

        // 输出结果
        System.out.println("BMI: " + BMI);
        if (sex == "男") {
            System.out.println("你的BMR是：" + BMR_male);
        }
        else {
            System.out.println("你的BMR是：" + BMR_female);
        }
    }
}
