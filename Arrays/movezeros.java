class Solution {
    public void moveZeroes(int[] nums) {
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                continue;
            }
            int temp=nums[j];
            nums[j]=nums[i];
            nums[i]=temp;
            j++;
        }   
     }
}

//otehr approach is swap all non zeros to front 1st now from j++ sttrat putting 0 using simple for loop