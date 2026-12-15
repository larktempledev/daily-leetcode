class Solution {
    boolean[][]memo;
    int m;
    int n;
    List<int[]> res = new ArrayList<>();
    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        memo = new boolean[m][n];
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                check(land, i, j);
            }
        }
        int[][]resArr = new int[res.size()][2];
        int idx = 0;
        for(int[] r : res) {
            resArr[idx] = r;
            idx++;
        }
        return resArr;
    }

    private void check(int[][] land, int i, int j) {
        if(i == m || j == n) return;
        if(memo[i][j]) return; 
        if(land[i][j] == 1) {
            int bri = i;
            int brj = j;
            while(bri + 1 < m && land[bri + 1][j] == 1) {
                bri++;
            }
            while(brj + 1 < n && land[i][brj + 1] == 1) {
                brj++;
            }
            mark(i,j,bri,brj);
            int[]arr = new int[]{i,j,bri,brj};
            res.add(arr);
        }
    }

    private void mark(int tli, int tlj, int bri, int brj) {
        for(int i = tli; i <= bri; i++) {
            for(int j = tlj; j <= brj; j++) {
                memo[i][j] = true;
            }
        }
    }
}
