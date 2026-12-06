class Solution:

    def encode(self, strs: List[str]) -> str:
        s=""
        n = len(strs)
        for i  in range(0,n):
            st = strs[i]
            s+=st
            if i<n-1:
                s+="$"
        return s

    def decode(self, s: str) -> List[str]:
        if s == "":
            return [""]
        
        sl = s.split("$")
        return sl



