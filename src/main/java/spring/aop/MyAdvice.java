package spring.aop;

public class MyAdvice {
    // AOP的实现流程
    // 1.导入依赖
    // 2.制作连接点方法
    // 3.制作共性功能（通知类和通知）
    // 4.绑定切入点和通知
    // 5.开启AOP功能
    // 6.测试
    public void myMethod(){
        System.out.println("我是通知类中的方法");
    }



}
