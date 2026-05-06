class Solution {
    public int[] twoSum(int[] numbers, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int count = 1;

        for(int i = 0 ; i < numbers.length; i++){

            int complement = target - numbers[i];

            if(map.containsKey(complement)){
                return new int[]{map.get(complement),i + count};
            }
            else {
                map.put(numbers[i], i + count);
            }
        }

        return new int[]{};
        
    }
}
