class Solution {
    int countCamelCase(String s) {
        int ci=0;
        // code here
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if((int)c>=65 && (int)c<=90){
                ci++;
            }
        }
        return ci;
    }
}