class Solution {
    public int[] productExceptSelf(int[] arr) {
        int n = arr.length;

        long pro = 1;
        int zero = 0;
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            if(arr[i]==0) zero++;
            else pro = pro* arr[i];
        }

        if(zero==0){
            for(int i=0;i<n;i++){
             
             ans[i] = (int) pro/arr[i];
          }
          return ans;
        }
        if(zero==1){
            for(int i=0;i<n;i++){
                if(arr[i]==0) ans[i] = (int) pro;
            }
            return ans;
        }

        return ans;
    }
}