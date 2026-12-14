class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(i % 2 != 0) {
                sb.append(shift(s.charAt(i - 1), c - '0'));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private char shift(char c, int x) {
        return (char) (c + x);
    }
}
