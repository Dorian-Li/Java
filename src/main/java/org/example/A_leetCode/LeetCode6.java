package org.example.A_leetCode;

public class LeetCode6 {
    // 需求：给定一个链表，删除链表的倒数第 n 个结点，并且返回链表的头结点。
    // 生成测试用例的代码，输入：head = [1,2,3,4,5], n = 2
    // 输出：[1,2,3,5]
    public static void main(String[] args) {
//        LeetCode6 solution = new LeetCode6();
        LeetCode6 solution = new LeetCode6();
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3)));
        ListNode result = solution.removeNthFromEnd(head, 3);
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        // 需求：给定一个链表，删除链表的倒数第 n 个结点，并且返回链表的头结点。
        ListNode dummy = new ListNode(); // 定义虚拟头节点
        dummy.next = head; // 虚拟头节点连接原链表
        ListNode slow = dummy; // 双指针定义快慢节点，用于遍历链表
        ListNode fast = dummy;
        if (fast.next == null) return null; // 如果只有一个节点的链表，则直接返回null
        // 快指针先走 n 步
        for (int i = 0; i < n; i++) fast = fast.next;
        // 快指针不为null，则遍历链表
        while (fast.next != null){
            fast = fast.next; //移动快指针
            slow = slow.next; //移动慢指针
        }
        slow.next = slow.next.next; // 删除倒数第 n 个节点
        return dummy.next; // 返回头节点
    }
    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

}


