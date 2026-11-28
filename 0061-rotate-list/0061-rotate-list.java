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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        // 1. Find the length of the list and reach the tail
        ListNode tail = head;
        int length = 1;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        // 2. Reduce k to effective rotations
        k = k % length;
        if (k == 0) {
            return head;
        }
        // 3. Make the list circular
        tail.next = head;
        // 4. Move (length - k) steps to find the new tail
        int stepsToNewTail = length - k;
        ListNode newTail = tail;
        while (stepsToNewTail > 0) {
            newTail = newTail.next;
            stepsToNewTail--;
        }
        // 5. Set the new head and break the circle
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }
}