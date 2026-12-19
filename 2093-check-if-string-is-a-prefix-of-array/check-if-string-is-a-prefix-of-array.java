class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            
            // Exact match found
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            
            // Exceeded target length without matching
            if (sb.length() > s.length()) {
                return false;
            }
        }
        
        // Exhausted all words without reaching s.length()
        return false;
    }
}
