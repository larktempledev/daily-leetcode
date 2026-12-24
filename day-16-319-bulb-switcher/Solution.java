class Solution {
    public int bulbSwitch(int n) {
        if(n <= 1) return n;
        int change = 2;
        int len = 1;
        int on = 1;
        while(len <= n) {
            len += change;
            len++;
            change += 2;
            if(len <= n)on++;
        }
        return on;
    }
}
