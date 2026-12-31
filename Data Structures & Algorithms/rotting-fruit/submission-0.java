class Solution {
    public int orangesRotting(int[][] grid) {

        int n = grid.length , m = grid[0].length , minute =0;
        int fresh =0 , rotten =0;
        Queue<int[]> q = new LinkedList<>();
        boolean vis[][] = new boolean [n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 1){
                    fresh++;
                }
                else if(grid[i][j] == 2){
                    rotten++;
                    q.add(new int [] {i,j});
                }
            }
        }


        while(!q.isEmpty()){
            int size = q.size();
            if(fresh == 0){
                return minute;
            }
            for(int i=0;i<size;i++){
                int k[] = q.remove();
                int x = k[0] , y = k[1];
                vis[x][y] = true;

                int dir [][] = {{1,0},{0,1},{-1,0},{0,-1}};

                for(int d[] : dir){
                    int a = d[0]+x , b = d[1]+y;

                    if(a>=0 && b>=0 && a<n && b<m && !vis[a][b] && grid[a][b] == 1 ) {
                        q.add(new int[] { a,b});
                        fresh--;
                        grid[a][b] = 2;
                    }
                }
            }
            minute++;

        }

        return  fresh == 0 ? minute : -1;

        
    }
}
