package org.example.thisDemo;

public class Student {

    String name;
    int age;
    char gender;

    public Student(String name, int age, char gender){
        // this是一个变量，在方法中用于拿到当前对象，用来解决变量名称冲突问题
        // 哪些对象调用这个方法，this就代表哪个对象
        // 标准有参构造器
            this.name = name;
            this.age = age;
            this.gender = gender;

    }
}
