class Solution:
    def findMin(self, nums: List[int]) -> int:
        low=0
        high=len(nums)-1
        smallest=float('inf')

        while(low<=high):
            middle=(high+low)//2
            if nums[low]<=nums[middle]:
                smallest=min(smallest,nums[low])
                low=middle+1
            else:
                smallest=min(smallest,nums[middle])
                high=middle-1
        return smallest        
        