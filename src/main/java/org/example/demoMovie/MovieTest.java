package org.example.demoMovie;

// 简易电影信息展示系统
public class MovieTest {
    public static void main(String[] args) {
        // 需求：1.展示电影的名称，价格
        // 2.允许用户根据电影编号（id）查询出某个电影的查询信息
        // 使用所学的OOP（面向对象的编程）实现上述需求
        Movies[] movies = new Movies[3]; // 展示的电影数量
        movies[0] = new Movies(1, "《肖申克的救赎》", "xxx", 9.7);
        movies[1] = new Movies(2, "《霸王别姬》", "xxx", 9.5);
        movies[2] = new Movies(3, "《阿甘正传》", "xxx", 9.6);

        // 3. 创建电影操作对象，进行业务操作
        MovieOperator movieOperator = new MovieOperator(movies);
        movieOperator.printAllMovies();
        movieOperator.searchMoviesId();


        }
}

