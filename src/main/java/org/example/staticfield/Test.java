package org.example.staticfield;

public class Test {
    public static void main(String[] args) {
        // 认识static修饰成员变量，特点，访问机制
        Student.name = "ldz";
        System.out.println(Student.name);
    }
}
