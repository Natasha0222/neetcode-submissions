class Solution:
    def heightChecker(self, heights: List[int]) -> int:
        copy=sorted(heights);
        unmatched=0
        for i in range(0,len(heights)):
            if copy[i]!=heights[i]:
                unmatched+=1
        return unmatched
        