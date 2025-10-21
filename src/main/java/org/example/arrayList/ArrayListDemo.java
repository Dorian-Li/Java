package org.example.arrayList;

import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        // 目标：学习ArrayList的使用
        // 创建一个ArrayList对象
        // 泛型：约束集合中元素的数据类型
        // 注意：泛型只能是引用数据类型，不能是基本数据类型
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");
        System.out.println(list);

        // 查看数据
        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));

        System.out.println("=======================");

        // 遍历集合
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        // 删除数据的几种方式
        list.remove(0); // 删除指定索引位置的数据
        System.out.println(list);
        System.out.println("=======================");
        list.remove("Python"); // 删除指定数据
        System.out.println(list);


    }
}
