class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);

        int left = 0;
        int maxFreq = 1;
        long sum = 0;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            while ((long) nums[right] * (right - left + 1) - sum > k) {
                sum -= nums[left];
                left++;
            }

            maxFreq = Math.max(maxFreq, right - left + 1);
        }

        return maxFreq;
    }
}

// ///method 2:(my try):class Solution {
//     public int maxFrequency(int[] nums, int k) {
//         Arrays.sort(nums);
//      int maxFreq=0;
//      int left =0;
//      long sum = 0;
//     for(int right=0;right<nums.length;right++){
//         sum+=nums[right];
//         long cost = (long)(right - left + 1) * nums[right] - sum;
//         if(cost<=k){
//            maxFreq = Math.max(maxFreq, right - left + 1);
//         }else{
//              while (cost > k) {
//                 sum -= nums[left];
//                 left++;
//                 cost = (long)(right - left + 1) * nums[right] - sum;
//             }
//         }
//     }

//     return maxFreq;
//     }
// }