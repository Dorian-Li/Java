package org.example.method;

public class MethodDemo {
    public static void main(String[] args) {
        // 掌握方法的定义和调用
        int sum = getSum(10, 20);

        System.out.println("和是： " + sum);
        System.out.println("------------------------");

        int sum2 = getSum(15, 30);
        System.out.println("和是： " + sum2);
        System.out.println("------------------------");

        System.out.println(getCode(6));
    }

    // 定义一个方法，求两个整数的和并返回
    public static int getSum(int a, int b) {
        return a + b;
    }

    // 无参数，无返回类型用void

    // 需求： 获取一个指定位数的验证码并返回
    // 需要接收数据 int len
    // 需要返回数据 String
    // 有参数有返回值的方法
    public static String getCode(int len) {
        String code = "";
        for (int i = 0; i < len; i++) {
            int r = (int) (Math.random() * 10);
            code += r;
        }
        return code;
    }
}
