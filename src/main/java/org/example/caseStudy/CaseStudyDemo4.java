package org.example.caseStudy;

public class CaseStudyDemo4 {
    public static void main(String[] args) {
        // 需求：开发一个斗地主游戏，只需要完成存牌和洗牌
        start();

        }

        // 定义一个方法
    public static void start(){
        // 1.动态初始化一个数组，存储54张牌
        String[] poker = new String[54]; // 用字符串数组，因为牌面有花色和数字

        // 2.准备四种花色和点数
        String[] colors = {"♠", "♥", "♣", "♦"};
        String[] numbers = {"2", "A", "K", "Q", "J", "10", "9", "8", "7", "6", "5", "4", "3"};

        // 3.先遍历点数，再遍历花色
        int index = 0; // 定义一个变量，用于记录数组的索引
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < colors.length; j++) {
                // 4.存入数组
                poker[index++] = colors[j] + numbers[i];
            }
        }

        // 5.存入大小王
        poker[index++] = "joker";
        poker[index] = "Joker";

        // 6.打印牌面
        for (int i = 0; i < poker.length; i++) {
            System.out.print(poker[i] + " ");
        }
        System.out.println();

        // 7.洗牌：把54张牌的数组中的元素打乱
        // 遍历数组，随机交换数组中的元素
        for (int i = 0; i < poker.length; i++) {
            // 随机生成一个索引
            int randomIndex1 = (int) (Math.random() * poker.length); // 范围：0-53
            int randomIndex2 = (int) (Math.random() * poker.length);
            // 交换数组中的元素
            String temp = poker[randomIndex2]; // 把当前遍历到的元素存入到临时变量中
            poker[randomIndex2] = poker[randomIndex1];
            poker[randomIndex1] = temp;
        }

        // 8.打印洗牌后的牌面
        System.out.println("洗牌后：");
        for (int i = 0; i < poker.length; i++) {
            System.out.print(poker[i] + " ");
        }


    }

}

