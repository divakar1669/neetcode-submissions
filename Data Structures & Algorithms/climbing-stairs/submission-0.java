class Solution {

    int dfs(int i , int n ){

        if(i>n ){
            return 0;
        }
        if(i == n){
            return 1;
        }

        return dfs(i+1,n)+ dfs(i+2,n);
    }
    public int climbStairs(int n) {
        return dfs(0,n);
    }
}
