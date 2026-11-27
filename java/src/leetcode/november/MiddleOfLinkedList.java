package leetcode.november;

public class MiddleOfLinkedList {

    static ListNode middleNode(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;

    }


    static void main(String[] args) {
        int[] input = {6, 5, 4, 3, 2, 1};

        ListNode list = null;
        for (int i : input) {
            list = new ListNode(i, list);
        }
        printLL(list);

        ListNode result = middleNode(list);

        printLL(result);


    }

    static void printLL(ListNode l) {
        ListNode temp = l;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

}
