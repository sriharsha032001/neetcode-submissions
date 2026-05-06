class Solution {
    public boolean hasDuplicate(int[] nums) {

        Set<Integer> values = new HashSet<>();

        for( int number : nums) {
            if(values.contains(number)){
                return true;
            }
            else {
                values.add(number);
            }
        }    
        return false;    
    }
}