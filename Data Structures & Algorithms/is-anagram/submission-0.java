class Solution {
    public boolean isAnagram(String s, String t) {

        Map<Character,Integer> sMap = new HashMap<>();
        Map<Character,Integer> tMap = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }

        for(char ch : s.toCharArray()) {
                sMap.put(ch , sMap.getOrDefault(ch,0)+1);
            }

         for(char ch : t.toCharArray()) {
            
                tMap.put(ch , tMap.getOrDefault(ch,0)+1);
            
         }

         return sMap.equals(tMap);

    }
}
