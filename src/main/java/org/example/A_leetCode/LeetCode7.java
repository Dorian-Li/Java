package org.example.A_leetCode;

import java.util.*;

public class LeetCode7 {


    static class Interval {
        int l, r;

        Interval(int l, int r) {
            this.l = l;
            this.r = r;
        }
    }

    // 核心算法
    public static int maxNonOverlap(List<Interval> list) {
        list.sort(Comparator.comparingInt(a -> a.r));
        int count = 0, lastEnd = 0;
        for (Interval in : list) {
            if (in.l > lastEnd) {
                count++;
                lastEnd = in.r;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        List<Interval> list = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            int l = sc.nextInt(), r = sc.nextInt();
            list.add(new Interval(l, r));
        }
        // 按右端点升序排序
        list.sort(Comparator.comparingInt(a -> a.r));

        int count = 0, lastEnd = 0;
        for (Interval in : list) {
            if (in.l > lastEnd) { // 不冲突则选
                count++;
                lastEnd = in.r;
            }
        }
        System.out.println(count);
    }


    public static void test(String[] args) {
        // 测试用例 1
        List<Interval> case1 = Arrays.asList(
                new Interval(1, 2),
                new Interval(2, 3),
                new Interval(3, 4)
        );
        System.out.println("Case1 输出: " + maxNonOverlap(new ArrayList<>(case1))); // 2

    }
}


