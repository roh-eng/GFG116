class Solution {
    int maxSubarraySum(int[] arr) {
        // Code here
        int sum=0;
        if(arr.length==1) return arr[0];
        int maxi=Integer.MIN_VALUE;
        for(int i:arr){
            sum+=i;
            if(sum>maxi){
                maxi=sum;
                maxi=Math.max(sum,maxi);
                
            }
            if(sum<0){
                sum=0;
            }
        }
        return maxi;
    }
}
