package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.println("Hello world!");
//        System.out.println("----------------------");
//        printThreeLines();
//        System.out.println("----------------------");
        printSum();

    }

    // 打印三行hw
    public static void printThreeLines() {
        for (int i = 0; i < 3; i++) {
            System.out.println("hw");
        }
    }

    // 求键盘输入的任意两个整数和
    public static void printSum() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入第一个整数：");
        int a = scanner.nextInt();
        System.out.println("请输入第二个整数：");
        int b = scanner.nextInt();
        System.out.println("两个整数的和为：" + (a + b));
    }

    public static int add(int a, int b) {
        return a + b;
    }

}