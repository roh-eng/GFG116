class Solution {
    ArrayList<Integer> bracketNumbers(String s) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        int j=0;
        for(int i=0;i<s.length();i++){
            
            char c=s.charAt(i);
            
            
            if(c=='(' ){
                j++;
                res.add(j);
                st.push(j);

            }
            else if(c==')' ){
                if(!st.isEmpty())
                {   
                    res.add(st.pop());
                    
                }
            }
        }
        return res;
    }
};