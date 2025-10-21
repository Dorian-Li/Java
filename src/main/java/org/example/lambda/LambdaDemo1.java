package org.example.lambda;

public class LambdaDemo1 {
    public static void main(String[] args) {
        // 目标：Lambda表达式的简化格式

        // 匿名内部类
        Animal a = new Animal() {
            @Override
            public void cry() {
                System.out.println("小狗汪汪汪");
            }
        };
        a.cry();
//        错误示范：Lambda并不是可以简化全部的匿名内部类，Lambda只能简化函数式接口的匿名内部类。
//        Animal a1 = () -> {
//            System.out.println("小狗汪汪汪");
//        };
//        a1.cry();

//        Swim s1 = new Swim() {
//            @Override
//            public void swimming() {
//                System.out.println("小狗正在游泳");
//            }
//        };
//        s1.swimming();


        //Lambda只能简化函数式接口的匿名内部类
        Swim s1 = () ->{
            System.out.println("小狗正在游泳");
        };
        s1.swimming();


    }



}


abstract class Animal{
    public abstract void cry();
}

interface Swim{
    void swimming();
}