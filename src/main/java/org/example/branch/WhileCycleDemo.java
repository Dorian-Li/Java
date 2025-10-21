package org.example.branch;

public class WhileCycleDemo {
    public static void main(String[] args) {
        // 认识while循环,while用于不知道循环次数的情况
        System.out.println(test1());
    }

    public static int test1() {
        int year = 0;
        double cash = 200000;
        double money = 100000;


        while (money < cash) {
            year++;
            money += 0.017*money;
        }
        return year;
    }
}


