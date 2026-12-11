from bisect import bisect_left

class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        flat = [item for sublist in matrix for item in sublist]
        position=bisect_left(flat,target)
        if position<len(flat) and flat[position]==target:
            return True
        return False
        