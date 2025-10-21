package org.example.scanner;
import java.util.Scanner;
public class ScannerDemo1 {
    public static void main(String[] args) {
        printUserId();
    }
    // 我是一个零基础小白，帮我写一个程序，让用户键盘输入用户名和年龄，然后打印出来
    public static void printUserId() {
        // 创建对象（得到Scanner扫描器对象）
        Scanner scanner = new Scanner(System.in);

        // 提示用户输入用户名和年龄
        System.out.println("请输入用户名：");
        String username = scanner.nextLine(); // 让程序在这一行暂停，等待用户输入后，按回车继续往下走
        System.out.println("你是：" + username);

        System.out.println("请输入年龄：");
        int age = scanner.nextInt(); // 让程序在这一行暂停，等待用户输入后，按回车继续往下走
        System.out.println("年龄:" + age);
    }
}

