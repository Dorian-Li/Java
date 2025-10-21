package org.example.inner;

public class Test {
    public static void main(String[] args) {
        // 认识匿名内部类，本质是一个子类，并创建了子类的对象
        // 通常作为一个对象参数传给方法
        // 匿名内部类格式：
        /* new 类名/接口名() {
            类体（一般是方法重写）
            };
         */

        Animal animal = new Animal() {
            // 方法重写
            @Override
            public void Score() {
                System.out.println("100分");
            }
        };
        animal.Score();
    }
}
