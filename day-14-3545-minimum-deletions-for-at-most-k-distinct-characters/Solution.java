class Solution {
    public int minDeletion(String s, int k) {
        int res = 0;
        //s = "abc", k = 2
        int[]count = new int[26];
        int distinct = 0;
        for(int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';
            if(count[index] == 0) distinct++;
            count[index]++;
        }
        // [1,1,1,0,0,0]
        // distinct = 3
        int toDelete = distinct - k;
        // toDelete = 1
        if(distinct <= k) return res;
        
        while(toDelete > 0) {
            int minVal = 17; // s has at most 16 letters, so every count is less than 17
            int minIdx = -1;
            // [1,1,1,0,0,0,...]
            for(int i = 0; i < 26; i++) {
                if(count[i] < minVal && count[i] != 0) {
                    minVal = count[i];
                    minIdx = i;
                }
            }
            // minVal = 1
            res += minVal; 
            count[minIdx] = 0;
            toDelete--;
        }
        return res;
    }
}
