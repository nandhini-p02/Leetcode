class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
    }
    public static void reverse(int arr[],int i,int j){
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
}
 //brute force
class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        int ans[]=new int[n];
        for(int i=0;i<nums.length;i++){
           ans[(i+k)%n]=nums[i];
        }
        // nums=ans;
        System.arraycopy(ans, 0, nums, 0, n);
    }
}
