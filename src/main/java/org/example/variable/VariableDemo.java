package org.example.variable;

public class VariableDemo {
    public static void main(String[] args) {
        printVariable();
        printdatatype();


    }

    public static void printdatatype() {
        // 帮我设计一个方法，打印出8种基本数据类型的变量
        // 1.整形变量
        short i = 10;
        byte j = 10;
        long k = 10;
        int a = 10;

        // 2.浮点型变量
        double b = 10.0;
        float f = 10.0f;

        // 3.字符型变量
        char c = 'a';

        // 4.字符串变量
        String d = "hello";
        System.out.println(d);
        // 5.布尔型变量
        boolean e = true;

    }

    public static void printVariable(){
        int age = 10;
        double score = 10.012344551515112331123213132132131;   // 保留16位有效数字
        float c = 10.0123454412512112313f;      // 只保留7位有效数字

        System.out.println(age);
        System.out.println(score);
        System.out.println(c);

        System.out.println("--------------------");
        // 微信钱包目前金额9.9，发出去5元，又收到6元，实时输出余额
        double money = 9.9;

        money -= 5; // 等价于 money = money - 5;
        money += 6; // 等价于 money = money + 6;
        System.out.println(money);

        System.out.println("--------------------");
        // 直接写进制数
        int i1 = 0B01100001; // 97的二进制，0B开头
        int i2 = 0141; // 97的八进制,0开头
        int i3 = 0x61; // 97的十六进制，0x开头
        System.out.println(i1);
        System.out.println(i2);
        System.out.println(i3);

    }
}
