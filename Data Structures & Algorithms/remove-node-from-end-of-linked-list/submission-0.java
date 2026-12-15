
/*
 * LeetCode 19: Remove Nth Node From End of List
 *
 * Status: Solved
 * Difficulty: Medium
 *
 * Pattern: Two Pointers + Dummy Node
 *
 * Problem:
 * Remove the nth node from the end of a singly linked list
 * and return the updated head.
 *
 * Approach:
 * - Create a dummy node before head. This makes it easier
 *   to remove the first node without a separate special case.
 * - Initialize two pointers, slow and fast, at dummy.
 * - Move fast forward n nodes. This creates a gap of n
 *   nodes between fast and slow.
 * - Move both pointers forward together until fast reaches
 *   the last node (fast.next == null).
 * - At this point, slow is immediately before the node
 *   that needs to be removed.
 * - Skip the target node by setting:
 *       slow.next = slow.next.next;
 * - Return dummy.next because the original head may have
 *   been removed.
 *
 * Key Insight:
 * Moving fast ahead by n nodes creates a fixed gap between
 * the pointers. When fast reaches the end, slow is positioned
 * immediately before the node we want to remove.
 *
 * Why Use a Dummy Node?
 * It handles edge cases, especially when the first node
 * needs to be removed. It also avoids separate head checks.
 *
 * Time Complexity: O(n)
 * - The list is traversed once.
 *
 * Space Complexity: O(1)
 * - Only two pointers and one dummy node are used.
 *
 * Edge Cases:
 * - Removing the only node in the list.
 * - Removing the first node.
 * - Removing the last node.
 * - A list containing multiple nodes.
 */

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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        // Create a dummy node before the head
        ListNode dummy = new ListNode(0, head);

        // Both pointers start at dummy
        ListNode slow = dummy;
        ListNode fast = dummy;

        // Move fast ahead by n nodes
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // Move both pointers until fast reaches the last node
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        // Skip the node we want to remove
        slow.next = slow.next.next;

        return dummy.next;
    }
}
