package org.example.caseStudy;

public class CaseStudyDemo5 {
    public static void main(String[] args) {
        // 需求：认识二维数组
//        array2D();
//        System.out.println("------------------------");
//        array2DGame(4);
        stoneGame(4);
    }

    public static void stoneGame(int a){
        // 1.初始化二维数组
        int[][] array = new int[a][a];



        // 2.遍历数组并赋值
        int count = 1;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = count++;
            }

        }

        // 3.打印数组
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + "\t");

            }
            System.out.println();
        }


    }

    // 定义一个方法
    public static void array2D() {
        // 1.初始化一个二维数组
        int[][] array = new int[3][4]; // 3行4列
        // 2.给二维数组中的元素赋值
        // 遍历二维数组，给数组中的元素赋值
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = (i + 1) * (j + 1);
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // 石头迷阵游戏
    public static void array2DGame(int n) {
        // 1.初始化一个二维数组
        int[][] array = new int[n][n]; // n行n列
        // 2.给二维数组中的元素赋值
        // 遍历二维数组，给数组中的元素赋值
        int count = 1;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = count++;
            }
        }
        printarray(array);
        System.out.println("------------------------");

        // 3.打乱二维数组中的元素顺序
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                // 生成行列索引
                int m = (int) (Math.random() * array.length);
                int p = (int) (Math.random() * array[i].length);

                // 交换数组中的元素
                int temp = array[m][p];
                // 把i j位置的数据存入到m p位置
                array[m][p] = array[i][j];
                array[i][j] = temp;

            }
        }printarray(array);
    }
        // 定义一个方法，用于打印二维数组
        public static void printarray(int[][] array) {
            // 遍历二维数组，打印数组中的元素
            for (int i = 0; i < array.length; i++) {
                for (int j = 0; j < array[i].length; j++) {
                    System.out.print(array[i][j] + "\t");

                }
                System.out.println();
            }

        }
}

