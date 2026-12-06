class Solution {
    public String convert(String s, int n) {
        int l = s.length();

        if (n == 1 || n == 0) {
          return s;
        }

        // ek cycle me 2*n - 2 characters aate hain
        int cycle = 2 * n - 2;
        
        // maximum required columns
        int row = ((l / cycle) + 1) * (n - 1);

        char [][] ch = new char[n][row];
        for(char[] ele : ch){
            Arrays.fill(ele,'\0');
        }
        int i=0;
        int j=0;
        int count =0;

        while(count<l){
            while(i<n && count<l){
                ch[i][j] = s.charAt(count);
                count++;
                i++;
            }
            i=i-2;
            j++;
            while(i>0 && count<l){
                ch[i][j] = s.charAt(count);
                count++;
                i--;
                j++;
            }
            i=0;// reset for next cycle ;
        }
        
        
        StringBuilder ans =new StringBuilder("");
        for(i=0;i<ch.length;i++){
            for(j=0;j<ch[0].length;j++){
                if(ch[i][j]!='\0'){
                    ans.append(ch[i][j]);
                }
            }
        }
        
        return ans.toString();
    }
}