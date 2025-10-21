package org.example.branch;

public class DeathCycleDemo {
    public static void main(String[] args) {
        // 认识死循环
    }

    // 1.用for循环实现死循环，打印hello
    public static void test1() {
        for (;;) {
            System.out.println("hello");
        }
    }

    // 2.用while循环实现死循环，打印hello
    public static void test2() {
        while (true) {
            System.out.println("hello");
        }
    }

    // 3.用do-while循环实现死循环，打印hello
    public static void test3() {
        do {
            System.out.println("hello");
        } while (true);
    }
}
