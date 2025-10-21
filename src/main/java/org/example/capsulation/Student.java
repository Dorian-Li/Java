package org.example.capsulation;

public class Student {

    private String name;
    private String major;
    private int age;
    private double score;

    public void setName(String name) {
        this.name = name;
    }

    // get and set
    public void setAge(int age) {
        if (age > 0 && age < 120) {
            this.age = age;
        }
        else {
            System.out.println("错误值");
        }
    }

    public int getAge(){
        return age;
    }
}
