class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] gridCounted = new int[m][n];
        int[][] gridCountedInverted = new int[m][n];
        int[][] memo = new int[m][n];
        int[][] memoInverted = new int[m][n];
        int res = 0;
        for(int i = m - 1; i >= 0; i--) {
            for(int j = 0 ; j < n; j++) {
                build(grid, i, j, gridCounted);
            }
        }
        for(int i = 0; i < m; i++) {
            for(int j = 0 ; j < n; j++) {
                buildInverse(grid, i, j, gridCountedInverted);
            }
        }
        for(int i = 0; i < m; i++) {
            for(int j = 0 ; j < n; j++) {
                if(gridCounted[i][j] > 0) {
                    int len = check(gridCounted, i, j, memo);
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
                if(gridCountedInverted[i][j] > 0) {
                    int len = checkInverted(gridCountedInverted, i, j,
                        memoInverted);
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
        int current = grid[i][j]; // max so far
        int right = checkInverted(grid, i-1, j+1, memo);
        int left = checkInverted(grid, i-1, j-1, memo);
        current = Math.min(Math.min(
            left > 0 ? left + 1 : 1, 
            right > 0 ? right +1 : 1), current);
        memo[i][j] = current;   
        return current;
    }

    private int check(int[][] grid, int i, int j, int[][] memo){
        if(i >= grid.length || j < 0 
        || j >= grid[0].length|| grid[i][j]==0){
            return 0;
        }
        if(memo[i][j] > 0) return memo[i][j];
        int current = grid[i][j]; // max so far
        int right = check(grid, i+1, j+1, memo);
        int left = check(grid, i+1, j-1, memo);
        current = Math.min(Math.min(
            left > 0 ? left + 1 : 1, 
            right > 0 ? right + 1 : 1), current);
        memo[i][j] = current;   
        return current;
    }

    private void build(int[][] gridRef, int i, int j, int[][] grid2Fill) {
        if(i < 0 || i >= gridRef.length 
            || j < 0 || j >= gridRef[0].length){
            return;
        } 
        if(gridRef[i][j] == 1) {
            if(i < gridRef.length - 1) {
                grid2Fill[i][j] = grid2Fill[i + 1][j] + 1;
            } else {
                grid2Fill[i][j] = 1;
            }
        }
    }
    private void buildInverse(int[][] gridRef, int i, int j, int[][] grid2Fill) {
        if(i < 0 || i >= gridRef.length 
            || j < 0 || j >= gridRef[0].length){
            return;
        } 
        if(gridRef[i][j] == 1) {
            if(i > 0) {
                grid2Fill[i][j] = grid2Fill[i - 1][j] + 1;
            } else {
                grid2Fill[i][j] = 1;
            }
        }
    }
}
