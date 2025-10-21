package org.example.object;

public class Score {
    String name;
    String gender;
    double scoreChinese;
    double scoreMath;

    public void printAllScore(){
        System.out.println(name + "的总成绩是：" + (scoreChinese + scoreMath));

    }

    public void printAveScore() {
        System.out.println(name + "平均成绩是：" + (scoreChinese + scoreMath) / 2);
    }
}
