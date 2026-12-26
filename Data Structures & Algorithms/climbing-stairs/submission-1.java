class Solution {
    int dp[];
    int dfs(int i , int n ){

        if(i>n ){
            return 0;
        }
        if(i == n){
            return 1;
        }

        if(dp[i]!=-1){
            return dp[i];
        }

        return dp[i] =  dfs(i+1,n)+ dfs(i+2,n);
    }
    public int climbStairs(int n) {

        this.dp = new int[n+1];

        Arrays.fill(dp,-1);
        return dfs(0,n);
    }
}
