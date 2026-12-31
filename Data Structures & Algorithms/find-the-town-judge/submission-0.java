class Solution {
    public int findJudge(int m, int[][] trust) {
        
        int n = m+1;
        int inDegree[] = new int[n];
        int outDegree[] = new int[n];

        for(int i[] : trust){
            int x = i[0] , y = i[1];
            inDegree[y]++;
            outDegree[x]++;
        }

        for(int i=1;i<n;i++){
            if(inDegree[i] == m-1 &&  outDegree[i] == 0){
                return i;
            }
            
        }

        return  -1;
    }
}