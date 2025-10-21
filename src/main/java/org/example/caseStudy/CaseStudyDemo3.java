package org.example.caseStudy;

public class CaseStudyDemo3 {
    public static void main(String[] args) {
        int count = 0;
        // 需求： 判断101-200之间的素数，并全部输出
        // 1.便利101-200之间的数字
        for (int i = 101; i <= 200; i++) {
            // 2.遍历过程中判断当前数字是否为素数，如果是，则输出
            if (judge(i)) {
                System.out.println(i);
                count++;
            }
        }
        System.out.println("一共有" + count + "个素数");
    }

    public static boolean judge(int num) {
        // 定义一个循环控制从2开始找到该数的一半，只要发现有一个数字可以整除num，说明num不是素数，返回false
        for (int i = 2; i <= num / 2; i++) {
            // 判断i是否能被j整除，如果能整除，说明i不是素数，跳出循环
            if (num % i == 0) {
                return false;
                }

            }
        return true;
        }
    }

