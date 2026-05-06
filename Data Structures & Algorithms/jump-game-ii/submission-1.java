class Solution {
    public int jump(int[] nums) {

        int jumps = 0;
        int left = 0;
        int maxArea = 0;
        int right = 0;

        while(right < nums.length - 1) {

        for(int i = left; i <= right; i++) {
            maxArea = Math.max(maxArea, i + nums[i]);
        }
        left = right + 1;
        jumps++;
        right = maxArea;

        }

        return jumps;
    }
}
