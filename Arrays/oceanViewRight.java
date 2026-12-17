
class Solution {
    public List<Integer> leaders(int[] nums) {
        int n = nums.length;
        int maxR = nums[n - 1];

        List<Integer> l = new ArrayList<>();
        l.add(maxR);

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] > maxR) {
                l.add(nums[i]);
            }

            maxR = Math.max(maxR, nums[i]);
        }

        Collections.reverse(l);
        return l;
    }
}