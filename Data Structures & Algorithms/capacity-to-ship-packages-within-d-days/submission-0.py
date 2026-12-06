class Solution:
    def shipWithinDays(self, weights: List[int], days: int) -> int:

        l,r,n = max(weights) , sum(weights) , len(weights)
        ans = -1

        def found(wi : int )-> bool :
            count =1
            _sum =0

            for i in range(0,n):
                if _sum+weights[i] > wi:
                    _sum =weights[i]
                    count+=1
                else:
                    _sum+=weights[i]
            
            return count<=days
                

        while l<=r:
            mid = (l+r)//2

            if found(mid):
                ans =mid
                r=mid-1
            else:
                l = mid+1
            
        return ans
