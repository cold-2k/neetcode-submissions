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
        ListNode 
            p1 = list1,
            p2 = list2,
            h = new ListNode(-1),
            c = h;
        
        while (p1 != null && p2 != null) {
            if (p1.val <= p2.val) {
                c.next = p1;
                p1 = p1.next;
            } else {
                c.next = p2;
                p2 = p2.next;
            }
            c = c.next;
        }

        // remaining non-null join
        c.next = p1 != null ? p1 : p2;

        return h.next;
    }
}