class Solution {
    public boolean isAnagram(String s, String t) {

        // creating hashmaps for each string
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }

        // we use toCharArray to convert each char in string to array
        for(char ch : s.toCharArray()) {
            // getOrDefault returns default value to 0 if key is no present in the Map
            sMap.put(ch , sMap.getOrDefault(ch,0)+1);

        }

        for(char ch : t.toCharArray()) {

            tMap.put(ch , tMap.getOrDefault(ch,0)+1);

        }

        return sMap.equals(tMap);

    }
}
