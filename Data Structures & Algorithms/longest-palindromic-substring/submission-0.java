class Solution {
    public String longestPalindrome(String s) {


        int n = s.length();
        int start = 0 , len = 0;


        for(int i=0;i<n;i++){

            int l = i , r= i;

            // odd lenght

            while(l>=0 && r<n && s.charAt(l) == s.charAt(r) ){
                if(r-l+1 > len){
                    start = l;
                    len = r-l+1;
                }
                l--;
                r++;
            }


            // even length 

            l = i ;
            r= i+1;

            while(l>=0 && r<n && s.charAt(l) == s.charAt(r) ){
                if(r-l+1 > len){
                    start = l;
                    len = r-l+1;
                }
                l--;
                r++;
            }

        }

        return s.substring(start,start+len);
        
    }
}
