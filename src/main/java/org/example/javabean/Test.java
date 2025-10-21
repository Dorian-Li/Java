package org.example.javabean;

public class Test {
    public static void main(String[] args) {


        // 无参构造器
        Student s1 = new Student();
        s1.setName("ldz");
        s1.setMajor("控制工程");
        s1.setAge(25);
        s1.setScore1(100);
        s1.setScore2(60);
        System.out.println(s1.getName());


        // 有参构造器
        Student s2 = new Student("ldz", "控制工程", 25, 100, 50);
        System.out.println(s2.getName());
        System.out.println(s2.getMajor());
        System.out.println(s2.getAge());
        System.out.println(s2.getScore1());


        // 创建一个操作对象专门负责对学生对象进行业务处理
        StudentOperator studentOperator = new StudentOperator(s1);
        studentOperator.printTotalScore();
        studentOperator.printAverageScore();


    }
}
