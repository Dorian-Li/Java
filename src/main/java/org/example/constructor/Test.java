package org.example.constructor;

public class Test {
    public static void main(String[] args) {
        // 认识类的构造器
        // 创建对象时，对象自动调用构造器
        Student s1 = new Student();
        Student s2 = new Student("zhangsan");

        Student t1 = new Student();
        t1.name = "lisi";
        t1.major = "computer";
        System.out.println(t1.name);
        System.out.println(t1.major);

        Student t2 = new Student("zhangsan1", 3);
        System.out.println(t2.name);
        System.out.println(t2.age);

    }
}
