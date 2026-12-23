
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        if (list2 == null) return list1;
        ListNode min = (list1.val < list2.val ? list1 : list2);
        ListNode max = (list1.val >= list2.val ? list1 : list2);
        ListNode result = min;
        ListNode head = result;
        min = min.next;
        while (min != null && max != null) {
            if (max.val < min.val) {
                result.next = max;
                max = max.next;
            } else {
                result.next = min;
                min = min.next;
            }
            result = result.next;
        }
        while (min != null) {
            result.next = min;
            min = min.next;
            result = result.next;
        }
        while (max != null) {
            result.next = max;
            max = max.next;
            result = result.next;
        }

        return head;
    }
}
