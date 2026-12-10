class Solution:
    def arrayChange(self, nums: list[int], operations: list[list[int]]) -> list[int]:
        graph={}
        for i in range(len(nums)):
            graph[nums[i]]=i
        for old_val,new_val in operations:
            idx=graph[old_val]
            nums[idx]=new_val
            graph[new_val]=idx
            del graph[old_val]
        return nums