package org.example.extend;


public class ExtendDemo2 {
    public static void main(String[] args) {

        // 方法重写的常用应用场景：子类重写object类的toString方法，以便于返回对象的内容
        // 声明不变，重新实现
        Student s = new Student("ldz", 18, '男');
        System.out.println(s); //打印s的地址，直接输出对象会调用object的toString方法，输出对象的地址
    }

static class Student{
        private String name;
        private int age;
        private char gender;

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                '}';
    }

    public Student(){

        }
        public Student(String name, int age, char gender){
            this.name = name;
            this.age = age;
            this.gender = gender;
        }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }
}


}
