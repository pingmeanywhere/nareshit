package leetcode.november;

public class MergeTwoSortedLists {

    static void printLL(ListNode l) {
        ListNode temp = l;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    static ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode temp = new ListNode(0);
        ListNode tail = temp;

        while (list1 != null && list2 != null) {

            if (list2.val < list1.val) {
                tail.next = list2;
                list2 = list2.next;
            } else {
                tail.next = list1;
                list1 = list1.next;
            }
            tail = tail.next;
        }

        if (list1 != null) {
            tail.next = list1;
        } else {
            tail.next = list2;
        }


        return temp.next;
    }

    static void main(String[] args) {

        int[] input1 = {5, 4, 3, 2, 0};
        int[] input2 = {8, 6, 5, 2, 2, 1};

        ListNode l1 = null;
        for (int i : input1) {
            l1 = new ListNode(i, l1);
        }
        ListNode l2 = null;
        for (int i : input2) {
            l2 = new ListNode(i, l2);
        }

        printLL(l1);
        printLL(l2);


        ListNode result = mergeTwoLists(l1, l2);


        System.out.println("Final Result : ");
        while (result != null) {
            System.out.print(result.val + " -> ");
            result = result.next;
        }

        System.out.println("null");

    }
}
