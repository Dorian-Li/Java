package org.example.A_leetCode;

public class LeetCode5 {
    // 需求：合并两个有序链表    (百度一面)
    // 将两个升序链表合并为一个新链表并返回，不改变两个链表的节点顺序
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // 双指针实现链表的遍历，比较两个链表的大小，小的放在新链表中，然后指针后移
        // 边界处理

//        if (list1 == null)
//            return list2;
//
//        if (list2 == null)
//            return list1;


        // 使用虚拟头节点简化操作，链表题无脑使用虚拟头节点
        ListNode dummy = new ListNode();
        // 设置指针指向虚拟头节点
        ListNode headNode = dummy;
//        ListNode node1 = list1;
//        ListNode node2 = list2;
        // 遍历两个链表，比较两个链表的大小，小的放在新链表中，然后指针后移
        while (list1 != null && list2 != null){
                if (list1.val <= list2.val){
                    headNode.next = list1; // 把list1的值连接到headNode的后面
                    list1 = list1.next; // 把list1的指针后移
                }else {
                    headNode.next = list2;
                    list2 = list2.next;
                }
                headNode = headNode.next;
        }

        // 遍历完其中一个链表后，把另一个链表的剩余部分直接赋给headNode
        if (list1 == null) {
            headNode.next = list2;
        }else {
            headNode.next = list1;
        }
        return dummy.next;


    }
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }


}


