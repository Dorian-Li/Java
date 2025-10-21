package org.example.constructor;

public class Student {

    String name;
    String major;
    int age;

    // 1.无参数构造器
    // 构造器：是一种特殊方法，不能写返回值类型，名称必须是类名
    public Student(){

        System.out.println("这是一个无参数构造器");
    }

    // 2.有参数构造器

    public Student(String n){
        name = n;
    }


    public Student(String n, int m){
        name = n;
        age = m;
    }
}
