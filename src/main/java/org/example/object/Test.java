package org.example.object;

public class Test {
    public static void main(String[] args) {
        // 目标： 学会创建对象，格式： 类名 对象名 = new 类名();
        // 1. 创建对象
        Star s1 = new Star();
        // 2. 给对象的属性赋值
        s1.name = "张无忌";
        s1.age = 28;
        s1.gender = "男";
        s1.height = 1.88;
        s1.weight = 75;
        // 3. 打印对象的属性值
//        System.out.println(s1.name);
//        System.out.println(s1.age);
//        System.out.println(s1.gender);
//        System.out.println(s1.height);
//        System.out.println(s1.weight);

        // 4. 再次创建对象
        Star s2 = new Star();
        s2.name = "赵敏";
        s2.age = 25;
        s2.gender = "女";
        s2.height = 1.70;
        s2.weight = 50;
//        System.out.println(s2.name);
//        System.out.println(s2.age);
//        System.out.println(s2.gender);
//        System.out.println(s2.height);
//        System.out.println(s2.weight);

        // 存成绩，并打印总成绩和平均成绩
        Score student1 = new Score();
        student1.name = "波牛";
        student1.gender = "女";
        student1.scoreChinese = 100;
        student1.scoreMath = 100;
        student1.printAllScore();
        student1.printAveScore();

        Score student2 = new Score();
        student2.name = "波仔";
        student2.gender = "男";
        student2.scoreChinese = 59;
        student2.scoreMath = 100;
        student2.printAllScore();
        student2.printAveScore();

    }
}
