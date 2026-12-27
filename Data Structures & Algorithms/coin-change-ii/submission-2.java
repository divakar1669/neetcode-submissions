class Solution {
    int max = Integer.MAX_VALUE -1  ;
    int res;
    int dp[];
    int help(int i ,int sum,  List<Integer> arr ){

        int n = arr.size();

        if(i>=n || i<0 || sum<0 ){
            return max;
        }

        if(sum == 0){
            res++;
            return 0;
        }

        // if(dp[i]!=-1){
        //     return dp[i];
        // }

        
        int take = max , notTake = max , x=arr.get(i);

        if(sum>=x){
            take = 1 + help(i , sum - x , arr );
        }
        notTake =  help(i+1,sum,arr);
        int ans = ( (take!=max) ? take : 0 ) + ( (notTake!=max) ? notTake : 0 ); 
        return dp[i] = ans;
        
    }

    public int change(int amount , int[] coins) {
        List<Integer> arr = new  ArrayList<>(  Arrays.stream(coins).boxed().toList() );
        Collections.sort(arr ,  Collections.reverseOrder() );
        this.dp = new int [amount+1];
        Arrays.fill(dp,-1);
        int ans =  help(0,amount,arr);
        return res;
    }
}
