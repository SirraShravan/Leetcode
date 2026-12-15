class Solution {
    public int[] minOperations(int[] nums) {
        List<Integer>list=new ArrayList<>();
        for(int i=1;i<(1<<14);i++){
            String binary=Integer.toBinaryString(i);
            String reversed =new StringBuilder(binary).reverse().toString();
            if(binary.equals(reversed)){
                list.add(i);
            }
        }
        int n=nums.length;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            int index=lowerbound(list,nums[i]);
            int min=Integer.MAX_VALUE;
            if(index<list.size()){
                min=Math.min(min,list.get(index)-nums[i]);
            }
            if(index>0){
                min=Math.min(min,nums[i]-list.get(index-1));
            }
            arr[i]=min;
    
    
            }
    return arr;
        
    }
     static int lowerbound(List<Integer> list,int x){
        int low=0;
        int high=list.size();
        while(low<high){
            int mid=low+(high-low)/2;
            if(list.get(mid)>=x){
                high=mid;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}