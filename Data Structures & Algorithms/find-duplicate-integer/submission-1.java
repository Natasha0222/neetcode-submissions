
/*
 * LeetCode 287: Find the Duplicate Number
 *
 * Status: Solved
 * Difficulty: Medium
 *
 * Pattern: Floyd's Cycle Detection (Tortoise and Hare)
 *           Two Pointers
 *
 * Problem:
 * Given an array of n + 1 integers where each number is
 * between 1 and n, find the one duplicated number.
 *
 * Approach:
 * Treat the array like a linked list, where each index
 * represents a node and nums[index] tells us the next node.
 *
 * Phase 1: Detect the cycle
 * - Initialize slow and fast pointers.
 * - Slow moves one step: slow = nums[slow].
 * - Fast moves two steps: fast = nums[nums[fast]].
 * - Continue until both pointers meet.
 * - This meeting point is somewhere inside the cycle,
 *   not necessarily at its beginning.
 *
 * Phase 2: Find the cycle entrance
 * - Reset slow to index 0.
 * - Keep fast at the first meeting point.
 * - Move both pointers one step at a time.
 * - They meet again at the entrance of the cycle.
 * - This cycle entrance corresponds to the duplicate number.
 *
 * Key Insight:
 * Since the array contains n + 1 elements but values can
 * only range from 1 to n, following the array values as
 * pointers eventually creates a cycle.
 *
 * Floyd's algorithm finds the entrance of this cycle,
 * which gives us the duplicate number.
 *
 * Why Not Use a HashSet?
 * A HashSet solution takes O(n) extra space, but this
 * problem requires O(1) extra space.
 *
 * Time Complexity: O(n)
 * - Both pointer phases take linear time.
 *
 * Space Complexity: O(1)
 * - Only two pointers are used; the array is not modified.
 *
 * Important:
 * - Do not confuse the first meeting point with the duplicate.
 * - The second phase is necessary to find the cycle entrance.
 * - Do not modify the original array.
 */

class Solution {
    public int findDuplicate(int[] nums) {
        int slow=nums[0];
        int fast=nums[nums[0]];

        while(slow!=fast){
            slow=nums[slow];
            fast=nums[nums[fast]];
        }
        slow=0;
        while(slow!=fast){
            fast=nums[fast];
            slow=nums[slow];
        }
        return slow;
    }
}
