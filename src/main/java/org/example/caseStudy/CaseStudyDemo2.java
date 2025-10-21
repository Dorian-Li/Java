package org.example.caseStudy;

import java.util.Random;
import java.util.Scanner;

public class CaseStudyDemo2 {
    public static void main(String[] args) {
        guess();
    }

    // 需求： 猜数字游戏
    // 1. 随机生成一个1-100之间的数字
    // 2. 让用户输入一个数字
    // 3. 判断用户输入的数字是否等于随机生成的数字
    // 3.1 如果小于生成的数字，输出你猜小了，继续猜
    // 3.2 如果大于生成的数字，输出你猜大了，继续猜
    // 3.3 如果等于生成的数字，输出恭喜你，猜对了，游戏结束

    public static void guess() {

        // 1.生成随机数
        // 方式1.Math.random()返回[0,1)之间的随机数
        int number = (int) (Math.random() * 100 + 1); // 随机生成一个1-100之间的数字

        // 方式2.Random生成随机数，Random生成[0.99]之间的随机数
        Random random = new Random();
        int number1 = random.nextInt(100) + 1; // 随机生成一个1-100之间的数字

        Scanner scanner = new Scanner(System.in);
        // 定义一个循环让用户一直猜测，直到猜中结束循环（死循环）
        while (true) {
            // 2.让用户输入一个数字
            System.out.println("请输入一个1-100之间的数字：");
            int guessNumber = scanner.nextInt();
            // 3.判断用户输入的数字是否等于随机生成的数字
            if (guessNumber < number1) {
                System.out.println("你猜小了，继续猜");
            } else if (guessNumber > number1) {
                System.out.println("你猜大了，继续猜");
            } else {
                System.out.println("恭喜你，猜对了，游戏结束");
                break; // 跳出循环
            }
        }

    }
}
