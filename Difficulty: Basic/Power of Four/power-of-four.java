class Solution {
    boolean isPowerOfFour(int n) {
        // code here
        for(int i=0;i<n;i++){
            if(Math.pow(4,i)==n){
                return true;
            }
        }
        return false;
    }
}