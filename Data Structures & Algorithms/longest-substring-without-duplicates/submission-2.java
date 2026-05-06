class Solution {
    public int lengthOfLongestSubstring(String s) {

        if(s.length() == 0) { return 0; }

        int left = 0;
        int maxLength = 1;

        HashMap<Character, Integer> map = new HashMap<>();

        for(int right = 0; right < s.length(); right++) {

            // empty set till here when i = 0;
           if(map.containsKey(s.charAt(right))) {
            left = Math.max(left , map.get(s.charAt(right))+1);

           }

            map.put(s.charAt(right), right);
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
        
    }
}
