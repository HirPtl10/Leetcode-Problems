class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        for(String word: words) {
            int j = 0;
            while(j < word.length() && i < s.length()) {
                if(s.charAt(i) != word.charAt(j)) {
                    return false;
                }
                i++;
                j++;
            }
            if(j != word.length()) return false;
            if (i == s.length()) return true;
        }

        return false;
    }
}