class Solution {
    public int maxArea(int[] arr) {
        int n = arr.length;

        int ans = 0;

        int left =0;
        int right = n-1;

        while(left<right){
            int a = arr[left];
            int b = arr[right];
            int area = (right-left)*Math.min(a,b);
            ans = Math.max(ans,area);

            if(a>b){
                right--;
            }
            else if(b>a){
                left++;
            }
            else{
                left++;
                right--;
            }
        }

        return ans;
    }
}