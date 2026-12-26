class Solution {
    int dp[];
    int help(int end , int i , int [] nums ){

        if(i>=end){
            return 0;
        }

        if(dp[i]!=-1){
            return dp[i];
        }

        int rob = nums[i] + help(end, i+2,nums);
        int notRob = 0 + help(end , i+1,nums);

        return dp[i] =  Math.max(rob,notRob);
    }
    public int rob(int[] nums) {
        int n = nums.length;

        if(n ==1 ){
            return nums[0];
        }
        this.dp = new int[n+1];

        Arrays.fill(dp,-1);
        int rob1 =help(n-1,0,nums) ;

        Arrays.fill(dp,-1);
        int rob2 =  help(n,1,nums) ;


        return Math.max(rob1,rob2);




    }
}
