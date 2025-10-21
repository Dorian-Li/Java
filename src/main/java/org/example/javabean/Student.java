package org.example.javabean;


// 实体类
public class Student {

    private String name;
    private String major;
    private int age;
    private double score1;
    private double score2;
    // 无参构造器


    public Student() {
    }

    // 有参构造器
    public Student(String name, String major, int age, double score1, double score2) {
        this.name = name;
        this.major = major;
        this.age = age;
        this.score1 = score1;
        this.score2 = score2;
    }


    // getters and setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getScore1() {
        return score1;
    }

    public void setScore1(double score1) {
        this.score1 = score1;
    }

    public double getScore2() {
        return score2;
    }

    public void setScore2(double score2) {
        this.score2 = score2;
    }



}
