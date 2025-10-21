package org.example.staticmethod;

public class Student {

    double score;
    // 静态方法，有static修饰，属于类持有，打印三次 "Hello, World!"
    public static void printHello() {
        for (int i = 0; i < 3; i++) {
            System.out.println("Hello, World!");
        }
    }

    // 实例方法，无static修饰，属于类持有
    public void printPass(){
        System.out.println(score >= 60 ? "Pass" : "Fail");
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }
}
