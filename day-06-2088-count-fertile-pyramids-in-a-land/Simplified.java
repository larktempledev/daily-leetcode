class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] memo = new int[m][n];
        int[][] memoInverted = new int[m][n];
        int res = 0;
        for(int i = 0; i < m; i++) {
            for(int j = 0 ; j < n; j++) {
                if(grid[i][j] > 0) {
                    int len = check(grid, i, j, memo);
                    int base = len * 2 - 1;
                    while(base >= 3) {
                        base-=2;
                        res++;
                    }
                }
            }
        }
        for(int i = m - 1; i >= 0; i--) {
            for(int j = 0 ; j < n; j++) {
                if(grid[i][j] > 0) {
                    int len = checkInverted(grid, i, j, memoInverted);
                    int base = len * 2 - 1;
                    while(base >= 3) {
                        base-=2;
                        res++;
                    }
                }
            }
        }
        return res;
    }

    private int checkInverted(int[][] grid, int i, int j, int[][] memo){
        if(i < 0 || j < 0 || j >= grid[0].length || grid[i][j]==0){
            return 0;
        }
        if(memo[i][j] > 0) return memo[i][j];
        int mid = checkInverted(grid, i-1, j, memo);
        int right = checkInverted(grid, i-1, j+1, memo);
        int left = checkInverted(grid, i-1, j-1, memo);
        int current = 1 + Math.min(Math.min(left, right), mid);
        memo[i][j] = current;   
        return current;
    }

    private int check(int[][] grid, int i, int j, int[][] memo){
        if(i >= grid.length || j < 0 
        || j >= grid[0].length|| grid[i][j]==0){
            return 0;
        }
        if(memo[i][j] > 0) return memo[i][j];
        int mid = check(grid, i+1, j, memo);
        int right = check(grid, i+1, j+1, memo);
        int left = check(grid, i+1, j-1, memo);
        int current = 1 + Math.min(Math.min(left, right), mid);
        memo[i][j] = current;   
        return current;
    }
}
