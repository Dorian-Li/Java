package org.example.branch;

public class TestCycleDemo {
    public static void main(String[] args) {
        // 认识循环嵌套
//        test1();
        test2();
    }

    // 1.打印4行5列的符号$
    public static void test1() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("$"); // println自带换行，print无换行操作
            }
            // 打印完1行要换行
            System.out.println();
        }
    }

    // 2.打印9x9乘法表
    public static void test2() {
        for (int i = 1; i <= 9; i++) {
            // 定义循环控制当前行的列信息
            for (int j = 1; j <= i; j++) {
                System.out.print(j + "x" + i + "=" + (i*j)+"\t");
            }
            System.out.println();// 换行
        }
    }
}
