package org.example.javabean;

public class StudentOperator {

    // 拿到学生对象
    private org.example.javabean.Student s; // 用于记住将来要操作的学生对象
    // 有参构造器
    public StudentOperator(Student s) {
        this.s = s;
    }
    // 打印学生对象的总成绩
    public void printTotalScore() {
        System.out.println(s.getName() + "的总成绩为：" + (s.getScore1() + s.getScore2()));

    }

    // 打印学生对象的平均成绩
    public void printAverageScore() {
        System.out.println("平均成绩为：" + (s.getScore1() + s.getScore2()) / 2);
    }
}
