package org.example.branch;

public class ForCycleDemo {
    public static void main(String[] args) {
        // 了解for循环的基本结构，用于知道循环次数的情况
        forCycle();
        System.out.println("=======================");
        System.out.println("结果为：" + getSum(10));
        System.out.println("=======================");
        getSum2();
        System.out.println("=======================");
        System.out.println("结果为：" + getSum3(3));
        System.out.println("=======================");
        getSum4();


    }
    // 打印三次hw
    public static void forCycle() {
        for (int t = 1; t <= 3; t++){
            System.out.println("HelloWorld");
        }

    }

    // 计算1-100的和（有返回值）
    public static int getSum(int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum = sum + i;
        }
        return sum;
    }

    // 计算1-100的和（无返回值）
    public static void getSum2() {
        // 计算1-100的和
        int sum = 0;
        for (int i = 0; i < 100; i++) {
            sum = sum + i;
        }
        System.out.println("结果为：" + sum);
    }

    public static int getSum3(int m) {
        // 计算1-100的和
        int sum = 0;
        for (int i = 1; i < m; i+=2) {
            sum = sum + i;
        }
        return sum;
    }

    // 计算1-100内的所有奇数和
    public static void getSum4() {
        // 计算1-100的和
        int sum = 0;
        for (int i = 1; i < 100; i+=2) {
            sum = sum + i;
        }
        System.out.println("结果为：" + sum);
    }



}
