class Solution {
    public int[] rearrangeArray(int[] nums) {
        int ans[]=new int[nums.length];
        int pc=0;
        int nc=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                ans[pc]=nums[i];
                pc+=2;
            }else{
                ans[nc]=nums[i];
                nc+=2;
            }
        }
        return ans;
    }
}

// o(n),o(n)