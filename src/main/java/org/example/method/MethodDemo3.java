package org.example.method;

public class MethodDemo3 {
    public static void main(String[] args) {
        // 在无返回值方法中单独使用return，提前结束方法

        divide(10, 0);
    }

    // 设计一个除法功能
    public static void divide(int a, int b) {
        if (b == 0) {
            System.out.println("除数不能为0");
            return; // 提前结束方法
        }
        System.out.println(a / b);
    }

}
