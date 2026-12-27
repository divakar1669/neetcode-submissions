class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        
        List<int[]> arr =new ArrayList<>();
        for(int i[] : intervals){
            arr.add(i);
        }

        Collections.sort(arr,(x,y)->(x[0] == y[0] ? x[1] - y[1] : x[0] - y[0]));

        int n = arr.size() , res = 0;
        int s = arr.get(0)[0] , e =  arr.get(0)[1];
        List<int[]> ans =new ArrayList<>();


        for(int i=1;i<n;i++){

            int s2 = arr.get(i)[0] , e2 = arr.get(i)[1];

            if(e>s2){
                res++;
                e=Math.max(e,e2);
            }
            else{
                ans.add(new int[]{s,e});
                s=s2;
                e=e2;

            }
        }

        ans.add(new int[]{s,e});

        return res == 0 ? 0 : res-1;        
    }
}
