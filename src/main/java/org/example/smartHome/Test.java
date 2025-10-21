package org.example.smartHome;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        // 需求：使用面向对象的方式设计智能家居控制系统，实现设备的开/关功能
        // 设备：电视、空调、洗衣机、灯
        // 设备功能：开/关
        // 1.定义设备类：创建对象代表所控制设备
        // 2.定义数组存储设备对象
        JD[] jds = new JD[4];
        jds[0] = new TV("小米电视",false);
        jds[1] = new AC("格力空调",true);
        jds[2] = new WM("美的洗衣机",true);
        jds[3] = new Lamp(" philips灯",false);
        // 3.为每个设备定义开关功能，并定义接口，让JD实现开关控制
        // 4.创建智能控制系统对象，控制设备开/关
        SmartHomeControl smartHomeControl = SmartHomeControl.getInstance(); // 获取单例对象
        // 5.控制不同设备
//        smartHomeControl.Control(jds[0]);
//        smartHomeControl.Control(jds[1]);
//        smartHomeControl.Control(jds[2]);
//        smartHomeControl.Control(jds[3]);
        // 6.提示用户操作（Scanner），并展示设备当前状态，并选择设备进行操作
        // 死循环保证用户可以一直操作
        while (true) {
            System.out.println("=========欢迎使用智能家庭控制系统=========");
            smartHomeControl.printAllStatus(jds); // 打印所有设备状态
            System.out.println("===========选择您要控制的设备：==========");
            Scanner scanner = new Scanner(System.in);
            String signal = scanner.next();
            // 7.根据用户输入选择设备进行操作
            switch (signal){
                case "1":
                    smartHomeControl.Control(jds[0]);
                    break;
                case "2":
                    smartHomeControl.Control(jds[1]);
                    break;
                case "3":
                    smartHomeControl.Control(jds[2]);
                    break;
                case "4":
                    smartHomeControl.Control(jds[3]);
                    break;
                case "exit":
                    System.out.println("退出系统");
                    return;
                default:
                    System.out.println("输入有误，请重新输入！");
                    break;
            }
        }

    }
}
