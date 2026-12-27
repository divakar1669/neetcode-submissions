class Solution {
    int max = Integer.MAX_VALUE -1  ;

    int help(int i ,int sum,  List<Integer> arr ){

        int n = arr.size();

        if(i>=n || i<0 || sum<0 ){
            return max;
        }

        if(sum ==0){
            return 0;
        }

        
        int take = max , notTake = max , x=arr.get(i);

        if(sum>=x){
            take = 1 + help(i , sum - x , arr );
        }
        notTake =  help(i+1,sum,arr);
        // System.out.println(i+ " :: "+" "+take+" "+notTake);
        return Math.min(take,notTake);
        
    }

    public int coinChange(int[] coins, int amount) {
        List<Integer> arr = new  ArrayList<>(  Arrays.stream(coins).boxed().toList() );
        Collections.sort(arr ,  Collections.reverseOrder() );
        int ans =  help(0,amount,arr);
        return ans == max ? -1 : ans;
    }
}
