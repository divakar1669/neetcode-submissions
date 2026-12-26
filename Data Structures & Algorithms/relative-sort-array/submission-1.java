class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        Map<Integer,Integer> map = new TreeMap<>();


        for(int i : arr1){
            map.put(i , map.getOrDefault(i,0)+1);
        }


        int i=0 , j =0 , n = arr1.length , m = arr2.length ;

        while(i<n && j<m ){
            int x = arr2[j];

            if(map.containsKey(x)){

                int val = map.get(x);
                for(int k=0;k<val;k++){
                    arr1[i++]=x;
                }
                map.remove(x);
            }


            j++;
        }


        for(Map.Entry<Integer,Integer> e : map.entrySet()){

                int key = e.getKey()  ,val = e.getValue();
                for(int k=0;k<val;k++){
                    arr1[i++]=key;
                }
        }

        return arr1;
        
    }
}