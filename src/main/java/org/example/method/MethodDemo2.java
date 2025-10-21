package org.example.method;

public class MethodDemo2 {
    public static void main(String[] args) {
        // 认识方法重载
    }

    // 定义一个方法打印一个整数
    public static void print(int a) {
        System.out.println(a);
    }

    // 定义一个重载方法
    public static void print(String a) {
        System.out.println(a);
    }

    // 定义一个重载方法
    public static void print(int a, int b) {
        System.out.println(a + b);
    }

    // ！！！方法重载只关心方法名称相同，形参列表不同（类型不同，个数不同，顺序不同），与返回值无关！！！
}
