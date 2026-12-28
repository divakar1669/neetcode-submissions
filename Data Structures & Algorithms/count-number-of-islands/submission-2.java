class Solution {
    int n,m;
    int dfs(int i,int j, char [][] grid , boolean vis[][]){

        int dir[][] = {{1,0},{-1,0},{0,-1},{0,1}};
        if(vis[i][j]){
            return 0;
        }
        vis[i][j] = true;
        int size =1;
        for(int d[] : dir ){
            int x = i+d[0] , y =j+d[1];
            if(x>=0 && y>=0 && x<n && y<m && !vis[x][y] && grid[x][y] == '1'){
               size+=dfs(x,y,grid,vis);
            }


        }

        return size;
    }
    public int numIslands(char[][] grid) {
        
        /*
        method 1 : use a dfs / bfs  with a visited array 

        method 2 : use a DSU to connect then and make it as a single component 

        */

        // method 1 ::

        n = grid.length ;
        m = grid[0].length ;
        int count = 0;

        boolean vis[][] = new boolean [n][m];


        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                if(grid[i][j] == '1' && !vis[i][j]){
                   int islandSize =   dfs(i,j,grid,vis);
                //    System.out.println(islandSize);
                    count++;
                }
                
            }
        }


        return count;
    }
}
