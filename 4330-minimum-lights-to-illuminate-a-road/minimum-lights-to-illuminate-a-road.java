class Solution {
    public int minLights(int[] arr) {
        int n = arr.length;
        
        // phase 1 mark position covered by existing bulb
        int[] diff = new int[n];

        for(int i=0;i<n;i++){
           
            if(arr[i]>0){
                int l = Math.max(0,i-arr[i]);
                int r = Math.min(n-1,i+arr[i]);

                diff[l]++;
                if(r+1<n) diff[r+1]--;
            }
         }
        
        // phase 2 build coverage array
        int cover = 0;

        for(int i=0;i<n;i++){

            cover += diff[i];

            if(cover>0){
                arr[i] = -1;
            }
        }
        
        // phase 3 grredy placement for bulb
        int ans = 0;

        int i=0;
        while(i<n){
            if(arr[i]!=0) {
                i++;
                continue;}

            if(i+1<n && arr[i]==0){
               arr[i+1] = 1;
               arr[i] =  -1; 
               if(i+2<n) arr[i+2] = -1;
               ans++;
            }
            if(arr[i]==0){
                arr[i] = -1;
                ans++;
            }
            i++;

        }

        return ans;
         
    }
}