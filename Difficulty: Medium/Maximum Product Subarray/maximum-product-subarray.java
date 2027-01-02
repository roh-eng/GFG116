class Solution {
    int maxProduct(int[] arr) {
        int maxVal = arr[0], minVal = arr[0], res = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < 0) {
                int t = maxVal;
                maxVal = minVal;
                minVal = t;
            }

            maxVal = Math.max(arr[i], maxVal * arr[i]);
            minVal = Math.min(arr[i], minVal * arr[i]);

            res = Math.max(res, maxVal);
        }

        return res;
    }
}