class Solution {
    public int swapBits(int n) {
        return ((n & 0x55555555) << 1) | ((n >>> 1) & 0x55555555);
    
    }
}
