class Solution {
    public int removeDuplicates(int[] nums) {
        int slow=1;
        for(int fast=1;fast<nums.length;fast++){
            if(nums[slow-1]!=nums[fast]){
                nums[slow]=nums[fast];
                slow++;
            }
        }
        return slow;


        // int slow=1;
        // int fast=1;
        // while(fast<nums.length){
        //     if(nums[slow-1]==nums[fast]){
        //         fast++;
        //         continue;
        //     }
        //     nums[slow]=nums[fast];
        //     slow++;
        //     fast++;
        // }
        // return slow;

        // for(int i=0;i<nums.length;i++){
            
        // }

        // HashMap<Integer,Integer> map = new HashMap<>();
        // for(int i=0;i<nums.length;i++){
        //     if(map.contains(nums[i])){
        //         int j=i+1;
        //         while(nums[i]==nums[j]){

        //         }
        //         nums[i]=nums[i+1];
        //         continue;
        //     }
        //     map.put(nums[i],1);
        // }
    }
}