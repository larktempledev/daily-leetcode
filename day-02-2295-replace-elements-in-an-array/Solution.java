class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        int res[] = new int[n];
        int[]map = new int[1000001];
        for(int i = 0; i < n; i++) {
            map[nums[i]] = i;
            res[i] = nums[i];
        }
        for(int i = 0; i < m; i++) {
            int idx = map[operations[i][0]];
            map[operations[i][1]] = idx;
            res[idx] = operations[i][1];
        }
        return res;
    }
}
