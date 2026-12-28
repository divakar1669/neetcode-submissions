class Solution {

    int n,m;
    int island = 0;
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

    public int closedIsland(int[][] grid) {

        /*
        here the idea is simple 

        from the borders traverse all 0 in a dfs and mark them as visited so we do not count them as islands 

        next for the rest of the island cells create a using the same logic of dfs it works 

        
        */


        n = grid.length ;
        m = grid[0].length ;
        int count = 0;

        boolean vis[][] = new boolean [n][m];


        // traverse all the 4 boundry and mark visited 

        for(int i=0;i<n;i++){
            int j = 0;
            if(grid[i][j] == island && !vis[i][j]){
                   int islandSize =   dfs(i,j,grid,vis);
            }
            j = m-1;
            if(grid[i][j] == island && !vis[i][j]){
                   int islandSize =   dfs(i,j,grid,vis);
            }
        }


        for(int j=0;j<m;j++){
            int i = 0;

            if(grid[i][j] == island && !vis[i][j]){
                   int islandSize =   dfs(i,j,grid,vis);
            }

            i = n-1;

            if(grid[i][j] == island && !vis[i][j]){
                   int islandSize =   dfs(i,j,grid,vis);
            }
        }


        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                if(grid[i][j] == island && !vis[i][j]){
                   int islandSize =   dfs(i,j,grid,vis);
                    count++;
                }
                
            }
        }


        return count;

    }
}
