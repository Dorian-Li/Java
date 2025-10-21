package org.example.staticfield;


// 实体类
public class Student {
    // 静态变量，有static修饰，属于类，只加载一份，可以被类和类的对象访问
    static String name;
    // 实例变量
    int age;
}
