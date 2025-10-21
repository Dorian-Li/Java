package org.example.branch;

public class DoWhileCycleDemo {
    public static void main(String[] args) {
        // 认识do-while循环，do-while循环先执行再判断，至少会执行一次
        test1();

    }
    // 使用do-while循环打印三次HelloWorld
    public static void test1(){
        int i = 0;
        do {
            System.out.println("HelloWorld");
        }while (i < 3);

    }

}


