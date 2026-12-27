class Solution {
    int dp[];
    int ways(int i , String s){
        
        if( i == s.length()){
            return 1;
        }

        if(dp[i]!=-1){
            return dp[i];
        }

        int takeIndex = 0 , takeNextIndex =0;

        int one = Integer.valueOf(s.substring(i,i+1));

        if(one == 0){
            return 0;
        }
        if(one>=1 && one <=9){
            takeIndex = ways(i+1,s);
        }
        int two = i+1<s.length() ?  Integer.valueOf(s.substring(i,i+2)) : 0;
        if(two>=10 && two<=26){
            takeNextIndex =  ways(i+2,s);
        }

        return dp[i] =  takeIndex + takeNextIndex;

    }

    public int numDecodings(String s) {
        int n = s.length();
        this.dp = new int [n];
        Arrays.fill(dp,-1);
        return ways(0,s);
        
    }
}
