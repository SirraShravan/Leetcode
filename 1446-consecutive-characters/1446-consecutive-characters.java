class Solution {
    public int maxPower(String s) {
        int n=s.length();
        int maxFreq=-1;
        char[]arr = s.toCharArray();
        int i=0,j=0;
        while(j<n){
            if(arr[i]==arr[j])j++;
            else{
                int freq=j-i;
                if(freq>maxFreq){
                    maxFreq=freq;
                }
                i=j;
            }
        }
         int freq=j-i;
                if(freq>maxFreq){
                    maxFreq=freq;
                }
                return maxFreq;
    }
}