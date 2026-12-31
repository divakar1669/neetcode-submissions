class Solution {
    int max = Integer.MAX_VALUE - 1 ;
    int n;
    int dp[];
    int help(int i , int[] cost){


        if(i >= n){
            return 0;
        }

        if( i == n-1){
            return cost[i];
        }

        if(dp[i]!=-1){
            return dp[i];
        }


        int takeNext = cost[i] + help(i+1,cost);
        int takeSecond = cost[i] + help(i+2,cost);

        return dp[i] =  Math.min(takeNext , takeSecond );

    }
    public int minCostClimbingStairs(int[] cost) {
        n = cost.length;
        dp = new int [n];
        Arrays.fill(dp,-1);
        int res =Math.min(  help(0,cost) , help(1,cost) );
        return res; 
    }
}
