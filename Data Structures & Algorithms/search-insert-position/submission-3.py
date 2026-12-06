class Solution:
    def searchInsert(self, nums: List[int], target: int) -> int:

        n ,l ,res = len(nums), 0 , 0
        r  = n-1

        while l<=r:
            mid = (l+r)//2
            if nums[mid] == target:
                res = mid
                return res
            elif (nums[mid] < target) :
                res = l
                l=mid+1
            else :
                r=mid-1
        return l
        