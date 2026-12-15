class Solution {
    public int countInvertedPyramid(int[][] arr){
        int n = arr.length;
        int m = arr[0].length;

        int[][] dp = new int[n][];
        for(int i=0;i<n;i++){
            dp[i] = arr[i].clone();
        }

        int ans =0;

        for(int i=1;i<n;i++){
            for(int j=1;j<m-1;j++){
               if(dp[i][j]==1 && dp[i-1][j]>=1){
                 dp[i][j] = Math.min(dp[i-1][j-1],dp[i-1][j+1])+1;
                 ans += dp[i][j]-1;
               }
            }
        }

        return ans;
    }
    public int countPyramids(int[][] arr) {
        
        int result = countInvertedPyramid(arr);

        int[][] reversed = new int[arr.length][];
        for(int i=0;i<arr.length;i++){
            reversed[i] = arr[arr.length-1-i];
        }


        result += countInvertedPyramid(reversed);
        return result;
    }
}