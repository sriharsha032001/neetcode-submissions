class Solution {
    public int subarraySum(int[] nums, int k) {

        int currentSum = 0;
        int count = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,1);

        for(int right = 0; right < nums.length; right++) {

            currentSum = currentSum + nums[right];

            if(map.containsKey(currentSum - k)) {

                count = count + map.get(currentSum - k);
            }

            map.put(currentSum, map.getOrDefault(currentSum , 0) + 1);
       }

       return count;
        
    }
}