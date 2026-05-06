class Solution {
    public int jump(int[] nums) {

        int count = 0;
        int left = 0;
        int right = 0;
        int maxReach = 0;

        while(right < nums.length - 1) {
            for(int i = left; i <= right; i++) {
                maxReach = Math.max(maxReach, i + nums[i]);
            }
            left = right + 1;
            count++;
            right = maxReach;
        }

        return count;
    }
}
