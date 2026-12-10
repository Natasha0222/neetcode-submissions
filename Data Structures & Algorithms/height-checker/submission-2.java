class Solution {
    public int heightChecker(int[] heights) {
        // 1. Count the frequency of each height (constraints: 1 <= heights[i] <= 100)
        int[] freq = new int[101];
        for (int h : heights) {
            freq[h]++;
        }

        int mismatches = 0;
        int currentHeight = 1;

        // 2. Compare original array against the sorted order implied by freq
        for (int i = 0; i < heights.length; i++) {
            // Skip heights that have 0 occurrences left
            while (freq[currentHeight] == 0) {
                currentHeight++;
            }

            // If the actual height doesn't match the expected sorted height
            if (heights[i] != currentHeight) {
                mismatches++;
            }

            // Use up one occurrence of this height
            freq[currentHeight]--;
        }

        return mismatches;
    }
}
