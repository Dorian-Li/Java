package org.example.inner;

public class Test4 {
    public static void main(String[] args) {
        // 目标：完成给数组排序，理解匿名内部类的使用
        // 准备一个学生类型的数组中，存放6个学生对象
        Student[] students = new Student[6];
        students[0] = new Student("zhangsan", 18, 1.75, '男');
        students[1] = new Student("lisi", 19, 1.76, '女');
        students[2] = new Student("wangwu", 20, 1.77, '男');
        students[3] = new Student("zhaoliu", 21, 1.78, '女');
        students[4] = new Student("qianqi", 22, 1.79, '男');
        students[5] = new Student("sunba", 23, 1.80, '女');

        // 需求：按照年龄升序排序，用血好的API实现
        // public static <T> void sort(T[] a, Comparator<? super T> c)
        // 参数T[] a：要排序的数组名，参数Comparator<? super T> c：比较器（指定排序规则）
//        Arrays.sort(students, new Comparator<Student>() {
//            @Override
//            public int compare(Student age1, Student age2) {
//                // 排序规则，自己制定
//                // 如果最左边对象    大于    右边对象，返回正整数
//                // 如果最左边对象    小于    右边对象，返回负整数
//                // 如果最左边对象    等于    右边对象，返回0
//                if (age1.getAge() > age2.getAge()){
//                    return 1;
//                } else if (age1.getAge() < age2.getAge()){
//                    return -1;
//                }
//                return 0;
//        }
//        });

        // 简化写法
//        Arrays.sort(students, new Comparator<Student>() {
//            @Override
//            public int compare(Student age1, Student age2) {
//
//                return age1.getAge() - age2.getAge(); // 升序
////                return age2.getAge() - age1.getAge(); // 降序
//            }
//        });

        // 简化写法2
//        Arrays.sort(students, (Student age1, Student age2) -> {
//            return age1.getAge() - age2.getAge(); // 升序
//        });



        // 简化写法3，参数类型可以全部省略
//        Arrays.sort(students, ( age1,  age2) -> {
//            return age1.getAge() - age2.getAge(); // 升序
//        });

        // 简化写法4，如果只有一个参数，还可以省略（）小括号，多个参数不能省略

        // 简化写法5，如果Lambda表达式只有一行代码，还可以省略{}大括号，同时省略分号和return关键字
//        Arrays.sort(students, ( age1,  age2) -> age1.getAge() - age2.getAge());


        // 遍历数组中的每个学生对象并输出
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);

        }
    }
}
