class Solution {
    public String longestPalindrome(String s) {
        int n =s.length();
        int [][]dp = new int [n][n];
        int maxLen =0;
        int start=0;
        for(int k=0;k<n;k++){
            int i=0;int j=k;
            while(j<n){
                if(i==j){
                    dp[i][j]=1;
                }
                else if(j==i+1){
                    if(s.charAt(i)==s.charAt(j)){
                        dp[i][j]=1;
                    }
                }
                else{
                    if(s.charAt(i)==s.charAt(j) && dp[i+1][j-1]==1){
                        dp[i][j]=1;

                    }
                }
                // whenever we find a palindrome, update maxLen
                if (dp[i][j] == 1 && (j - i + 1) > maxLen) {
                    maxLen = j - i + 1;
                    start = i;
                }

                i++;
                j++;
            }
            
        }
        // for(int k=n-1;k>=0;k--){
        //     int i=0;int j=k;
        //     while(j>=0){
        //         if(dp[i][j]==1){
        //             return s.substring(i,j+1);
        //         }
                
        //     i++;
        //     j--;
        //     }
        // }
        return s.substring(start,maxLen+start);
    }

}

// Method 1 brute force method 
// public boolean ispalindrom(String s){
//         int n = s.length();
//         int i=0;
//         int j=n-1;
//         while(j>=i){
//             if(s.charAt(i)!=s.charAt(j)) return false;
//             i++;
//             j--;
//         }
//         return true;
//     }
//     public String longestPalindrome(String s) {
//         int n = s.length();
//         if(n==1) return s;
//         int ans =1;
//         String t ="";
//         for(int i=0;i<n;i++){
//             for(int j=i;j<n;j++){
//                 if(ispalindrom(s.substring(i,j+1)) && (j-i+1)>ans){
//                     ans = Math.max(ans,j-i+1);
//                     t = s.substring(i,j+1);

//                 }
//             }
//         }
//         return t;
//     }
