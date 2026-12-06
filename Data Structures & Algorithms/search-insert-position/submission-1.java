class Solution {
    public int searchInsert(int[] nums, int target) {
        


        int n = nums.length , l=0, r=n-1 , res = 0;

        while(l<=r){

            int mid = l+ (r-l)/2;

            if(nums[mid] == target){
                res = mid;
                r=mid-1;
                // return mid;
            }
            else if (nums[mid]<target){
                l=mid+1;
                res = l;
            }
            else{
                r =mid-1;
            }
        }

        return res;





    }
}