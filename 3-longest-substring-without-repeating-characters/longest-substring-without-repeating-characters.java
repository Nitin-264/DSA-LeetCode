class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int n = s.length();
        if(n==1) return 1;

        int len = 0;
        HashSet<Character> set = new HashSet<>();
        int i=0;
        int j=0;
        while(j<n){
            char ch = s.charAt(j);
          
             while(set.contains(ch)){
                set.remove(s.charAt(i));
                i++;
             }
             set.add(ch);
             len= Math.max(len,j-i+1);
             j++;
        
        }

        // len = Math.max(len,j-i);
        
        return len;
    }
}