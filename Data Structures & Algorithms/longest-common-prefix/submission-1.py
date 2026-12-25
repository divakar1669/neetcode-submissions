class Solution:
    def longestCommonPrefix(self, strs: List[str]) -> str:

        pre = strs[0]
        n = len(strs)

        for i in range(1,n):
            now = strs[i]
            x,y = len(pre) , len(now)
            a,b =   0,0
            if x==0 or y==0:
                return ""
            while a<x and b<y:
                if pre[a] != now[b]:
                    pre = pre[:a]
                    break
                a+=1
                b+=1
        return pre
            



        