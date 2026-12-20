//thr binary search modify v1
class Solution {
    public static int firstOccurence(int nums[],int target){
        int n=nums.length;
        int ans=-1;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid] == target){
                ans=mid;
                high=mid-1;
            }else if(nums[mid]>target){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
       public static int lastOccurence(int nums[],int target){
        int n=nums.length;
        int ans=-1;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid] == target){
                ans=mid;
                low=mid+1;
            }else if(nums[mid]>target){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int firstidx=firstOccurence(nums,target);
        if(firstidx == -1){
            return new int[]{-1,-1};
        }
        return new int[]{firstidx,lastOccurence(nums,target)};
    }
}



//modifieed binary search into finding lowerbound and uper obund easier through normal binary srch
class Solution {
    public static int lowerBound(int nums[],int target,int n){
        int low=0;
        int high=n-1;
        int ans=n;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>=target){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
         public static int upperBound(int nums[],int target,int n){
        int low=0;
        int high=n-1;
        int ans=n;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>target){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
     return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int lb=lowerBound(nums,target,nums.length);
        if(lb == nums.length || nums[lb] != target){
            return new int[] {-1,-1};
        }
        int up=upperBound(nums,target,nums.length);

        return new int[]{lb,up-1};
    }
}
