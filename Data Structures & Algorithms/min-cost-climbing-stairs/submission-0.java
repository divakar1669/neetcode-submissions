class Solution {
    int max = Integer.MAX_VALUE - 1 ;
    int n;
    int help(int i , int[] cost){


        if(i >= n){
            return 0;
        }

        if( i == n-1){
            return cost[i];
        }


        int takeNext = cost[i] + help(i+1,cost);
        int takeSecond = cost[i] + help(i+2,cost);

        return Math.min(takeNext , takeSecond );

    }
    public int minCostClimbingStairs(int[] cost) {
        n = cost.length;
        int res =Math.min(  help(0,cost) , help(1,cost) );
        return res; 
    }
}
