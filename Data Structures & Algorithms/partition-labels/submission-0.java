class Solution {
    public List<Integer> partitionLabels(String s) {
        int left = 0;
        int right = 0;

        List<Integer> result = new ArrayList<>();
        int[] frequency = new int[26];

        for(int i = 0; i < s.length(); i++) {
            frequency[s.charAt(i) - 'a'] = i;
        }

        for(int i = 0; i < s.length(); i++) {
            
            right = Math.max(right , frequency[s.charAt(i) - 'a']);

            if(i == right) {
                result.add(right - left + 1);
                left = right + 1;
            }
        }

        return result;
    }
}
