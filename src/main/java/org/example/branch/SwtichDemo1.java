package org.example.branch;

import java.util.Scanner;

public class SwtichDemo1 {
    public static void main(String[] args) {
        // 认识switch语句
        switchDemo();
    }

    // 给我介绍一下switch语句
    public static void switchDemo() {
        // 定义变量

        Scanner scanner = new Scanner(System.in); // 创建对象
        System.out.println("请输入你的性别：");
        String sex = scanner.next();
        // 写一个switch语句，判断num的值，输出对应的星期几
        switch (sex) {
            case "男":
                System.out.println("你是男生");
                break;
            case "女":
                System.out.println("你是女生");
                break;
            default:
                System.out.println("输入有误");
        }
    }

}
