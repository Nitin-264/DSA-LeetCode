class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n>m) return false;

        int[] leftfirstfree = new int[n];
        int[] rightfirstfree = new int[n];

        Arrays.fill(leftfirstfree,100001);
        Arrays.fill(rightfirstfree,-1);

        int j=0;

        for(int i =0;i<n;i++){

            while(j<m && s.charAt(i)!=t.charAt(j)){
                j++;
            }

            if(j==m) break;

            leftfirstfree[i] = j+1;
            j++;
        }

        j= m-1;
        for(int i =n-1;i>=0;i--){

            while(j>=0 && s.charAt(i)!=t.charAt(j)){
                j--;
            }

            if(j<0) break;

            rightfirstfree[i] = j-1;
            j--;
        }
        
        for(int i =0;i<n;i++){
            int leftfree = (i-1>=0)?leftfirstfree[i-1]:0;
            int rightfree = (i+1<n)?rightfirstfree[i+1]:m-1;

            if(leftfree<=rightfree){
                return true;
            }
        }

        return false;
        
    }
}