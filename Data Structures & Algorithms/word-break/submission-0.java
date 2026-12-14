
/*
 * LeetCode 139: Word Break
 *
 * Pattern: Dynamic Programming (1D Boolean DP) + HashSet
 *
 * Approach:
 * - Use dp[i] to indicate whether the first i characters of s
 *   can be segmented into valid dictionary words.
 * - Initialize dp[0] = true because the empty prefix is valid.
 * - Convert wordDict into a HashSet for efficient word lookups.
 * - Use two loops to examine every possible split position:
 *     i = ending position of the current prefix.
 *     j = starting position of the candidate final word.
 * - If dp[j] is true and s.substring(j, i) exists in the
 *   dictionary, mark dp[i] = true.
 * - Break once a valid segmentation is found for dp[i].
 *
 * Key Insight:
 * A prefix is valid if an earlier prefix is valid AND the
 * remaining substring is a dictionary word.
 *
 * Time Complexity:
 * O(n^2) commonly quoted; O(n^3) strict worst case in Java
 * due to substring creation and hashing.
 *
 * Space Complexity:
 * O(n + m), where n = s.length() and m = dictionary size.
 */
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp=new boolean[s.length()+1];
        dp[0]=true;

        Set<String>dictSet=new HashSet<>(wordDict);
        for(int i=1; i<=s.length(); i++){
            for (int j=0; j<i; j++){
                if(dp[j] && dictSet.contains(s.substring(j,i))){
                    dp[i]=true;
                }
            }
        }
        return dp[s.length()];
        
    }
}
