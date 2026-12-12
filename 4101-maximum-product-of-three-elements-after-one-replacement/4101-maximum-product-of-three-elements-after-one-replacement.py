class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        n=len(nums)
        for i in range(len(nums)):
            nums[i]=abs(nums[i])
        nums.sort()
        return max(10**5*nums[n-1]*nums[n-2],10**5*nums[n-1]*nums[n-2])
