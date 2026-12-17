class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int max = 0;
        int currentStart = 0;
        int[]dp = new int[n];
        dp[0] = 1;
        while(currentStart + 1 < n) {
            int currentEnd = currentStart + 1;
            int currentDiff = nums[currentEnd] - nums[currentStart];
            while(currentEnd + 1 < n &&
            nums[currentEnd + 1] - nums[currentEnd] == currentDiff) {
                dp[currentEnd] = currentEnd - currentStart + 1;
                currentEnd++;
            }
            int currentLength = currentEnd - currentStart + 1;
            dp[currentEnd] = currentLength;
            max = Math.max(max, Math.min(n, currentLength+1));

            if(currentStart - 2 >= 0 && nums[currentStart] - nums[currentStart - 2] == currentDiff * 2) {
                if(currentStart - 3 >= 0 &&
                nums[currentStart - 2] - nums[currentStart - 3] == currentDiff) {
                    max = Math.max(max, dp[currentStart - 2] + currentLength + 1);
                } else {
                    max = Math.max(max, currentLength + 2);
                }
            }
            if(currentEnd + 2 < n && nums[currentEnd + 2] - nums[currentEnd] == currentDiff * 2) {
                max = Math.max(max, currentLength + 2);
            }
            currentStart = currentEnd;
        }

        return max;
    }
}
