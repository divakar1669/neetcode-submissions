class Solution {
    public int lengthOfLongestSubstring(String s) {


        Map<Character,Integer> map = new HashMap<>();
        int n = s.length() ,max =1 , count =0;
        if(n<=0){
            return 0;
        }
        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            if(map.containsKey(c)){
                int prev = map.get(c);
                int len = i - prev ;
                max = Math.max(max,len);
                map.put(c,i);
                count=1;
            }
            else{
                map.put(c,i);
                count++;
                max = Math.max(max,count);
            }
        }

        return max;
        
    }
}
