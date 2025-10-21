package org.example.employee_system;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        // 需求：创建一个用户管理系统，实现对用户信息的增删改查

    }
    // 需要定义一个静态的集合，用于存储用户信息
    private static ArrayList<User> allUsers = new ArrayList<>();
    // 定义一个方法，用于添加用户信息
    static {
        allUsers.add(new User("ldz", "123456", "ldz666"));
        allUsers.add(new User("xsn", "666666", "xsn666"));
        allUsers.add(new User("lxl", "ldz5201314", "lxl666"));
    }
}
