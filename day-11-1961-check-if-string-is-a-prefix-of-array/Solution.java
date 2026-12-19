class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int pointerS = 0;
        int currentWordIdx = 0;
        while(pointerS < s.length()
        && currentWordIdx < words.length) {
           String w = words[currentWordIdx];
           int pointerW = 0;
           while(pointerW < w.length()) {
                if(w.charAt(pointerW) !=
                s.charAt(pointerS)) {
                    return false;
                }
                pointerW++;
                pointerS++;
                if(pointerS == s.length()
                && pointerW != w.length()) {
                    return false;
                }
           }
           if(pointerW == w.length()) {
            pointerW = 0;
            currentWordIdx++;
           }
        }
        return pointerS == s.length();
    }
}
