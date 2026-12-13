package Leetcode.Arrays;
import java.util.*;
// o(n) as hash map provides o(1) lookup but tradeoff is sc is also o(1)
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int complement = target-nums[i];
            if(map.containsKey(complement)){
                return new int[] {i,map.get(complement)};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }
}

// o(n2)
//  int[] ans = new int[2];
//         for(int i=0;i<nums.length-1;i++){
//             int j=i+1;
//             while(j<nums.length){
//                 if(nums[i]+nums[j]==target){
//                    ans = new int[]{i, j};
//                     break;
//                 }
//                 j++;
//             }
//         }
//         return ans;
