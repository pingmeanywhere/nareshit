package leetcode.november;

public class PalindromeLinkedList {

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


    }
}
