class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(t.length() < s.length()) return false;
        int noReplacementIndex = 0;
        int withReplacementIndex = 0;
        for(int i = 0; i < t.length(); i++) {
            if(withReplacementIndex < s.length()
                && s.charAt(withReplacementIndex) == t.charAt(i)) {
                withReplacementIndex++;
            }
            if(noReplacementIndex + 1 > withReplacementIndex) {
                withReplacementIndex = noReplacementIndex + 1;
            }
            if(noReplacementIndex < s.length()
                && s.charAt(noReplacementIndex) == t.charAt(i)) {
                noReplacementIndex++;
            }
        }
        return withReplacementIndex >= s.length();
    }
}
