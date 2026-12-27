class Solution {
    int max = Integer.MAX_VALUE -1  ;
    int res;
    int dp[][];
    int help(int i ,int sum,  List<Integer> arr ){

        int n = arr.size();

        if(sum == 0){
            return 1;
        }

        if(i>=n || i<0 || sum<0 ){
            return 0;
        }


        if(dp[i][sum] !=-1){
            return dp[i][sum];
        }
        
        int take = 0 , notTake = 0 , x=arr.get(i);

        if(sum>=x){
            take =  help(i , sum - x , arr );
        }
        notTake =  help(i+1,sum,arr);
        int ans = ( (take!=max) ? take : 0 ) + ( (notTake!=max) ? notTake : 0 ); 
        return dp[i][sum] = ans;
        
    }

    public int change(int amount , int[] coins) {
        List<Integer> arr = new  ArrayList<>(  Arrays.stream(coins).boxed().toList() );
        Collections.sort(arr ,  Collections.reverseOrder() );
        int n = arr.size();
        this.dp = new int [n][amount+1];
        for(int i[] : dp){
            Arrays.fill(i,-1);
        }
        int ans =  help(0,amount,arr);
        return ans;
    }
}
