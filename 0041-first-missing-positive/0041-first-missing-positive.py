class Solution:
    def firstMissingPositive(self, nums: list[int]) -> int:
        l=set()
        for n in nums:
            l.add(n)
        for i in range(1,len(nums)+2):
            if i not in l:
                return i
        return -1