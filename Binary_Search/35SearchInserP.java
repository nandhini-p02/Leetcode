class Solution {
    public int searchInsert(int[] nums, int target) {
         int low=0;
        int high=nums.length-1;
        int mid=0;
        while(low<=high){
             mid=(low+high)/2;
            if(nums[mid]==target){
                return mid;
            }else if(target<nums[mid]){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
       return low;

    }
}

//in all cases we noticed taht el sits at low idex after the while loop end and we dotn find out targett