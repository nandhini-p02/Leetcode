class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int xor=0;

         for(int i=0;i<=n;i++){
            xor^=i;
        }

        for(int i=0;i<n;i++){
            xor^=nums[i];
        }
        
        return xor;
    }
}

class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int xor=0;

         for(int i=0;i<=n;i++){
            xor^=i;
        }

        for(int i=0;i<n;i++){
            xor^=nums[i];
        }
        
        return xor;
    }
}

class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        if (n == 0 || nums[0] != 0) {
            return 0;
        }

        if (nums[n-1] != n) {
            return n;
        }

        for (int i = 1; i < n; i++) {
            if (nums[i] - nums[i-1] != 1) {
                return nums[i] - 1;
            }
        }

        return -1;
    }
}


