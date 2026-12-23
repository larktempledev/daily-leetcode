class Solution {
    public long appealSum(String s) {
        long res = 0;
        int n = s.length();
        int sum = 0;
        int[]lastSeen = new int[26];
        boolean[]seen = new boolean[26];
        for(int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            if(!seen[c]) {
                sum += i + 1; // new letter, every substring ending here gets +1
            } else {
                sum += i - lastSeen[c]; // only substrings starting after lastSeen[c] gain +1
            }
            res += sum;
            lastSeen[c] = i;
            seen[c] = true;
        }
        return res;
    }
}
