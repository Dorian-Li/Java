package org.example.inner;

public class Test2 {
    public static void main(String[] args) {
        // 搞清楚匿名内部类的使用方式，通常作为一个对象参数传给方法
        // 需求：学生和老师参加游泳比赛

        Swim s1 = new Swim(){
            @Override
            public void Swimming(){
                System.out.println("学生参加游泳比赛");
            }
        };
        Start(s1);

        Start(new Swim(){
            @Override
            public void Swimming(){
                System.out.println("老师参加游泳比赛");
            }
    }
    );
    }

    // 设计一个方法实现上述需求（使用匿名内部类）
    public static void Start(Swim s){
        System.out.println("比赛开始==============");
        s.Swimming();
        System.out.println("比赛结束==============");
    }




// 定义接口存储游泳方法
interface Swim{
    void Swimming();
}
}
