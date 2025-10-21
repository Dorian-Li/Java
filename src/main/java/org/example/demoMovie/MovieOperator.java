package org.example.demoMovie;

import java.util.Scanner;

// 电影操作类
public class MovieOperator {
    private Movies[] movies; // 电影数组

    // 有参构造器
    public MovieOperator(Movies[] movies) {
        this.movies = movies;
    }

    // 打印全部电影信息
    public void printAllMovies() {
        for (int i = 0; i < movies.length; i++) {
            Movies m = movies[i];
            System.out.println(m.getId() + "\t" + m.getName() + "\t" + m.getActor() + "\t" + m.getPrice());
        }
        System.out.println();
    }

    // 根据id查找电影
    public void searchMoviesId() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入电影id：");
        int Id = scanner.nextInt();
        // 遍历movies数组查找对应ID号
        for (int i = 0; i < movies.length; i++) {
            Movies m = movies[i];
            if (m.getId() == Id){
                System.out.println("电影id：" + m.getId() + "\t" + "电影名称：" + m.getName() + "\t" + "主演：" + m.getActor() + "\t" + "价格：" + m.getPrice());
                return;
            }

        }System.out.println("未找到该电影");

    }
}

