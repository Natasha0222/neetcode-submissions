
/*
 * Problem: Product of Array Except Self
 * LeetCode: 238
 * Difficulty: Medium
 *
 * Pattern: Prefix and Suffix Products
 *
 * Key Observation:
 * The product of all elements except the current element
 * can be calculated by multiplying the product of all
 * elements to its left by the product of all elements
 * to its right.
 *
 * Approach:
 * 1. Traverse from left to right, storing prefix products
 *    in the output array.
 * 2. Traverse from right to left, maintaining a running
 *    suffix product.
 * 3. Multiply each output element by its corresponding
 *    suffix product.
 *
 * Why this approach?
 * Avoids repeatedly calculating products for every index.
 * Also handles zeros naturally without division.
 *
 * Complexity:
 * Time: O(n) - Two linear traversals.
 * Space: O(1) - Constant auxiliary space,
 *        excluding the output array.
 *
 * Edge Cases:
 * - Array containing one zero.
 * - Array containing multiple zeros.
 * - Array containing negative numbers.
 *
 * Revisit: 2 days, 1 week, 2 weeks.
 */

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prefix=1;
        int suffix=1;
        int[]output=new int[nums.length];
        output[0]=prefix;
        for (int i=1; i<nums.length; i++){
            output[i]=output[i-1]*nums[i-1];
        }
        for(int x=output.length-1; x>-1; x--){
            output[x]=suffix*output[x];
            suffix=suffix*nums[x];
        }
        return output;
    }
}  
