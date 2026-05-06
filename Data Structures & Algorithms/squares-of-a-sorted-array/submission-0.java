class Solution {
    public int[] sortedSquares(int[] nums) {

        int leftPointer = 0;
        int rightPointer = nums.length - 1;

        int n = nums.length;

        int[] result = new int[n]; 

        while(leftPointer <= rightPointer) {

            int leftSq = nums[leftPointer] * nums[leftPointer];
            int rightSq = nums[rightPointer] * nums[rightPointer];

            if(leftSq >= rightSq) {

                result[n - 1] = leftSq;
                n--;
                leftPointer++;
            }  
            else {
                result[n - 1] = rightSq;
                n--;
                rightPointer--;
            }
        }

        return result;
        
    }
}