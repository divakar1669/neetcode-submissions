class Solution {
    int n,m;
    int island = 1;

    int dfs(int i,int j, int [][] grid , boolean vis[][]){

        int dir[][] = {{1,0},{-1,0},{0,-1},{0,1}};
        if(vis[i][j]){
            return 0;
        }

        vis[i][j] = true;
        int size =1;
        for(int d[] : dir ){
            int x = i+d[0] , y =j+d[1];
            if(x>=0 && y>=0 && x<n && y<m && !vis[x][y] && grid[x][y] == island){
               size+=dfs(x,y,grid,vis);
            }


        }

        return size;
    }


    public int maxAreaOfIsland(int[][] grid) {

        n = grid.length ;
        m = grid[0].length ;
        int max = 0;

        boolean vis[][] = new boolean [n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                if(grid[i][j] == island && !vis[i][j]){
                   int islandSize =   dfs(i,j,grid,vis);
                    max=Math.max(max,islandSize);
                }
                
            }
        }


        return max;
        
    }
}
