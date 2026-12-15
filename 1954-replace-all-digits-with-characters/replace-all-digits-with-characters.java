class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuffer ans = new StringBuffer("");
        for(int i=0;i<n;i++){
            if(i%2==0){
                ans.append(s.charAt(i));
            }
            else{
                char ch = (char)((int)s.charAt(i-1) + (s.charAt(i)-'0') );
                ans.append(ch);
            }
        }

        return ans.toString();
    }
}