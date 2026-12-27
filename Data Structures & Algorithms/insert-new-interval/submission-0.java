class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {


        // step 1 merge all the intervals in 1 single array

        List<int[]> arr =new ArrayList<>();
        for(int i[] : intervals){
            arr.add(i);
        }
        arr.add(newInterval);

        // sort it in creasing order

        Collections.sort(arr,(x,y)->(x[0] == y[0] ? x[1] - y[1] : x[0] - y[0]));

        // step 2 merge over lapping intervals 
        int n = arr.size();
        int s = arr.get(0)[0] , e =  arr.get(0)[1];
        List<int[]> ans =new ArrayList<>();


        for(int i=1;i<n;i++){

            int s2 = arr.get(i)[0] , e2 = arr.get(i)[1];

            if(e>=s2){
                e=Math.max(e,e2);
            }
            else{
                ans.add(new int[]{s,e});
                s=s2;
                e=e2;

            }
        }

        ans.add(new int[]{s,e});

        int m = ans.size();

        int res[][] = new int [m][2];
        int j=0;
        for(int i[] : ans){
            res[j++]=i;
        }

        return res;

        
    }
}
