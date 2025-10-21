package org.example.finalDemo;

public class FinalDemo1 {
    // 认识final关键字
    // final修饰变量，变量只能被赋值一次
    // 方法不能被重写，类不能被继承
    /*
        变量有：
        1. 成员变量
        静态成员变量 + 实例成员变量
        2. 局部变量
     */
    // 常量名称全部大写，多个单词用下划线连接
    public static final String SCHOOL_NAME = "黑马程序员";
    private final double rate = 3.14;
//    rate = 3.16; // 编译报错

}

final class A {
    // final修饰的类不能被继承
}
//class B extends A {
//    // 编译报错
//}
