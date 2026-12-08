class Solution:
    def minimumAverageDifference(self, nums: list[int]) -> int:
        n=len(nums)
        pref=[0]*n
        pref[0]=nums[0]
        for i in range(1,n):
            pref[i]=pref[i-1]+nums[i]
        total=pref[n-1]
        min_index=0
        ans=float('inf')
        for i in range(0,n):
            left=pref[i]//(i+1)
            right=0 if i==n-1 else (total-pref[i])//(n-(i+1))
            dif=abs(left-right)
            if dif<ans:
                ans=dif
                min_index=i
        return min_index

