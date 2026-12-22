class Solution {
    int[][][][] f;
    public boolean possiblyEquals(String s1, String s2) {
        f = new int[s1.length()+1][s2.length()+1][2][1000];
        for(int i = 0; i <= s1.length(); i++) {
            for(int j = 0; j <= s2.length(); j++) {
                for(int k = 0; k < 2; k++) {
                    Arrays.fill(f[i][j][k], -1);
                }
            }
        }
        return dfs(0,0,0,0,s1,s2);
    }
    private boolean dfs(int i, int j, int which, int rest, String s1, String s2) {
        if(f[i][j][which][rest] != -1) {
            return f[i][j][which][rest] == 1;
        }
        boolean res = false;
        if(which == 0) { // read s2
            if(j == s2.length()) {
                res = i == s1.length() && rest == 0;
            } else if(Character.isLetter(s2.charAt(j))) {
                if(rest == 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
                    res = s2.charAt(j) == s1.charAt(i) ? dfs(i+1,j+1,0,0,s1,s2) : false;
                }
                else if(rest >= 1) {
                    res = dfs(i,j+1,0,rest-1,s1,s2);
                } else { // s2 ahead by 1
                    res = dfs(i,j+1,1,1,s1,s2);
                }
            } else { // is digit
                int number = 0;
                int position = j;
                while(position < s2.length() && Character.isDigit(s2.charAt(position))) {
                    number = number * 10 + (s2.charAt(position) - '0');
                    boolean ok;
                    if(number <= rest) { // s1 is still ahead
                        ok = dfs(i, position + 1, 0, rest - number, s1,s2);
                    } else { // s2 ahead
                        ok = dfs(i, position + 1, 1, number - rest, s1,s2);
                    }
                    if(ok) {
                        res = true;
                        break;
                    }
                    position++;
                }
            }
        } else {
            if(i == s1.length()) {
                res = j == s2.length() && rest == 0;
            } else if(Character.isLetter(s1.charAt(i))) {
                if(rest == 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
                    res = s2.charAt(j) == s1.charAt(i) ? dfs(i+1,j+1,0,0,s1,s2) : false;
                }
                else if(rest >= 1) {
                    res = dfs(i+1,j,1,rest-1,s1,s2);
                } else { // s1 ahead by 1
                    res = dfs(i+1,j,0,1,s1,s2);
                }
            } else { // is digit
                int number = 0;
                int position = i;
                while(position < s1.length() && Character.isDigit(s1.charAt(position))) {
                    number = number * 10 + (s1.charAt(position) - '0');
                    boolean ok;
                    if(number <= rest) { // s2 is still ahead
                        ok = dfs(position + 1, j, 1, rest - number, s1,s2);
                    } else { // s1 ahead
                        ok = dfs(position + 1, j, 0, number - rest, s1,s2);
                    }
                    if(ok) {
                        res = true;
                        break;
                    }
                    position++;
                }
            }
        }
        f[i][j][which][rest] = res ? 1 : 0;
        return res;

    }
}
