class Solution:

    def encode(self, strs: List[str]) -> str:
        s=None
        n = len(strs)
        for i  in range(0,n):
            if s == None :
                s =""
            st = strs[i]
            s+=st
            if i<n-1:
                s+="$"
        return "$$" if s == None else s

    def decode(self, s: str) -> List[str]:
        if s == "":
            return [""]
        if s == "$$" :
            return []
        sl = s.split("$")
        return sl



