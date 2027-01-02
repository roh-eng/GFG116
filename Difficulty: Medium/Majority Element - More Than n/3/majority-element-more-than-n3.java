class Solution {
    public ArrayList<Integer> findMajority(int[] arr) {
        // code here
        HashMap<Integer,Integer> res = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            res.put(arr[i], res.getOrDefault(arr[i], 0) + 1);
        }
        ArrayList<Integer> r=new ArrayList<>();
       for (Map.Entry<Integer,Integer> entry:res.entrySet()) {
           int key=entry.getKey();
           int value=entry.getValue();
            if (value > (arr.length / 3)) {
                r.add(key);
            }
        }
        Collections.sort(r);
        return r;
    }
}