class Solution {
    public int minimumAverageDifference(int[] arr) {
        int n = arr.length;

        long[] pre = new long[n];
        //int[] suff = new int[n];
        long sum =arr[0];
        pre[0] = arr[0];
        //suff[n-1] = arr[n-1];

        for(int i =1;i<n;i++){
           pre[i] = pre[i-1] + arr[i];
        //    suff[n-i-1] = suff[n-i] + arr[n-i-1];
           sum = sum + arr[i];
        }

        for(int i=0;i<n;i++){
            System.out.print(pre[i]+"  ");
        }

        int ans = Integer.MAX_VALUE;
        long diff = Integer.MAX_VALUE;

        for(int i =0;i<n;i++){
            int x = i+1;
            int y = n-i-1;
            long diff1 =0;
            if(i==n-1) diff1 = pre[n-1]/n ;
            else diff1 = Math.abs( pre[i]/x - (sum-pre[i])/y );

            if(diff1<diff){
                ans = i;
                diff = diff1;
            }
            

        }
        return ans;
    }
}