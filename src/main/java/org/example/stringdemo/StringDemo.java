package org.example.stringdemo;

public class StringDemo {
    public static void main(String[] args) {
        // 目标：掌握创建字符串对象，先封装，再调用
        // 方法1.直接用“”创建字符串对象
        // 只有”“这种方式创建的字符串对象，会存储在字符串常量池中，且只存储一份
        String s1 = "abc";
        System.out.println(s1);
        System.out.println(s1.length());

        // 方法2.通过构造器创建字符串对象，存放在堆中
        String s2 = new String(); // 不推荐
        System.out.println(s2);

        String s3 = new String("ldz"); // 不推荐
        System.out.println(s3);

        System.out.println("===================================");
        // 封装字符串对象并调用方法
        String s4 = "ldz";
        String s5 = new String("ldz");

        // 判断字符串内容是否相等，不能用==，用equals()方法
        System.out.println(s4.equals(s5)); // true
    }
}
