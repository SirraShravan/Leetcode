class Solution {
    public int maxPower(String s) {
        int n=s.length();
        int[] power=new int[n];
        Arrays.fill(power,1);
        for(int i=1;i<n;i++){
            if(s.charAt(i)==s.charAt(i-1)){
                power[i]=power[i-1]+1;
            }else{
                continue;
            }
        }
        Arrays.sort(power);
        return power[n-1];
        
    }
}