package org.example.type;

public class TypeDemo1 {
    public static void main(String[] args) {
        // 认识自动类型转换，强制类型转换
        byte a = 10;
        print(a); // 自动类型转换，小范围的a转成大范围的b
        print2(a);

        int i = 20;
        // 强制类型转换，大范围的i转成小范围的j，类型 变量2 = （类型）变量1
        byte j = (byte) i;
        System.out.println(j);

        int m = 1120;
        // 超出范围，会产生数据丢失
        byte n = (byte) m;
        System.out.println(n);

        double x = 10.8888;
        int y = (int) x; // 浮点型转整型，会产生数据丢失
        System.out.println(y);
    }
    public static void print(int b) {
        System.out.println(b);
    }

    public static void print2(double c) {
        System.out.println(c);
    }

    public static void print3(double j) {
        System.out.println(j);
    }

}
