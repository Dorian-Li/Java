package org.example.inner;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Test3 {
    public static void main(String[] args) {
        // 介绍匿名内部类的使用场景
        // 需求： 创建一个登录窗口，窗口只有一个登录按钮
        JFrame win = new JFrame("登录窗口");
        win.setSize(400, 300); // 窗口大小
        win.setLocationRelativeTo(null); // 居中显示
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 关闭窗口时退出程序

        JPanel panel = new JPanel(); // 创建面板
        win.add(panel);
        JButton btn = new JButton("登录");
        panel.add(btn);

        // java要求必须给该按钮添加一个监听器，才能实现点击按钮后执行相应的操作
        // 开发中不是主动去写匿名内部类，而是用别人的功能的时候，别人让我们写一个匿名内部类，我们才会写！
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("登录成功666");
            }
        });
//        btn.addActionListener(new ClickListener());


        // 简化写法
        btn.addActionListener(e -> System.out.println("登录成功666"));

        win.setVisible(true);
    }
}

class ClickListener implements ActionListener {
    public void actionPerformed(ActionEvent e){
        System.out.println("登录成功");
    }
}
