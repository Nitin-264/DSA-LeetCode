class Solution {
    public int minSubArrayLen(int target, int[] arr) {
        int n = arr.length;

        int ans = n;

        int left = 0;
        int right =0;
        int sum =0;

        for(int i =0;i<n;i++){
            sum+=arr[i];
        }
        if(sum<target) return 0;
        sum =0;
        while(right<n){
           
           while(right<n && sum<target){
            sum+= arr[right];
            right++;
           }

           

           while(left<n && sum>=target){
            sum -= arr[left];
            left++;
           }
           ans = Math.min(ans,right-left+1);
        }

        return ans;
    }
}