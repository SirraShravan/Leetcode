class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
    int[] freq=new int[26];
    int count=0;
    Arrays.fill(freq,0);
    for(char ch:s.toCharArray()){
        freq[ch-'a']++;
    }Arrays.sort(freq);
    for(int i=0;i<26-k;i++){
        count+=freq[i];
    }
return count;

      

    }
}