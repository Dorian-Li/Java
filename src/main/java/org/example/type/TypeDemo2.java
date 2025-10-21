package org.example.type;

public class TypeDemo2 {
    public static void main(String[] args) {
        // 表达式的自动类型提升
        System.out.println(calc(10, 20, 30.0, 'a'));
        printOperator(10);
        logicOperator(1, 11);
    }

    public static double calc(int a, int b, double c, char d) {
        return a+b+c+d; // 表达式最终结果类型由最高级类型决定
    }
    // byte short char运算时会自动提升为int，最终结果为int类型

    public static void printOperator(int a) {
        a++;
        System.out.println(a);
    }

    // 需求： 逻辑运算符&和&&的区别
    public static void logicOperator(int a, int b) {
        // 逻辑运算符&：无论左边是否为true，右边都会执行
        // 逻辑运算符&&：如果左边为false，右边不会执行

            System.out.println(a > 10 && ++b > 10);
            System.out.println(b);

    }
}
