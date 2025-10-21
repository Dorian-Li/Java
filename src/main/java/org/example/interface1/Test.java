package org.example.interface1;

public class Test {
    public static void main(String[] args) {
        // 认识接口
        System.out.println(A.SCHOOL_NAME);

        // 接口不能创建对象
        // 类只能单继承，但一个类可以实现多个接口
    }

}

// 1、接口不能创建对象
// 2、一个类实现多个接口，多个接口中有同样的静态方法不冲突。
// 3、一个类继承了父类，同时又实现了接口，父类中和接口中有同名方法，默认用父类的。
// 4、一个类实现了多个接口，多个接口中存在同名的默认方法，不冲突，这个类重写该方法即可。
// 5、一个接口继承多个接口，是没有问题的，如果多个接口中存在规范冲突则不能多继承。




// 接口可以多继承
// 接口中所有的方法都是public的，所有的属性都是public static final的
interface A1{
    void run();
}
interface A2{
    void go();
}
interface A3 extends A1,A2{
    void stop();
}

class B implements A3{

    @Override
    public void run() {

    }

    @Override
    public void go() {

    }

    @Override
    public void stop() {

    }
}


