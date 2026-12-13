class Solution {
    public String replaceDigits(String s) {
      
        char[] arr=s.toCharArray();

       int n=s.length();
       for(int i=1;i<n;i+=2){
        int k=arr[i]-'0';
        arr[i]=(char)(arr[i-1]+k);
  
       }
       return new String(arr);
    }
}