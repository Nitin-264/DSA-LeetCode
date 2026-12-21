class Solution {
    public String common(String a ,String b){

        int n = Math.min(a.length(),b.length());
        StringBuffer sb = new StringBuffer("");
        for(int i=0;i<n;i++){
            if(a.charAt(i)==b.charAt(i)){
                sb.append(a.charAt(i));
            }
            else{
                break;
            }
        }
        return sb.toString();
    }
    public String longestCommonPrefix(String[] arr) {
        
        int n = arr.length;

        String res = arr[0];

        for(int i =1;i<n;i++){
            
            res = common(res,arr[i]);
        }

        return res;

    }
}