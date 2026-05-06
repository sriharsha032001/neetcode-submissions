class Solution {
    public boolean checkValidString(String s) {
        int maxOpen = 0;
        int minOpen = 0;

        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '(') {
                maxOpen++;
                minOpen++;
            }
            if(s.charAt(i) == ')') {
                maxOpen--;
                minOpen--;
            }
            if(s.charAt(i) == '*') {
                maxOpen++;
                minOpen--;
            }

            if(maxOpen < 0){
                return false;
            }   
            minOpen = Math.max(minOpen, 0);
       }
       if(minOpen == 0) {
        return true;
       }

       return false;
    }
}
