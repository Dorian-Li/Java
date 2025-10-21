package org.example.staticmethod;

public class Test {
    public static void main(String[] args) {
        // 1.调用静态方法
        Student.printHello();

        // 2.调用实例方法
        Student s1 = new Student();
        s1.setScore(50);
        s1.printPass();
    }

    // 静态方法：用于只需要做一个功能且不需要访问对象的数据，定义为静态方法
    // 常用于做工具类，比如Math类，Arrays类等
    // 实例方法：如果是对象的行为，用于访问对象的数据，定义为实例方法
}
