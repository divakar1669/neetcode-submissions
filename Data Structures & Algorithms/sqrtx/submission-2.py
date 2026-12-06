class Solution:
    def mySqrt(self, x: int) -> int:

        if x<=0:
            return 0
        l=1
        r=x
        res =-1

        while l<=r:
            m = l+(r-l)//2
            if m*m == x:
                res =  m
                return res
            elif m*m < x:
                l=m+1
                res = m
            else:
                r = m-1
        return res
        