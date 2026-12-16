class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int max = 1;
        int[] prevLength = {0,0};
        int currentStart = 0;
        int currentLength = 1;
        for(int i = 1; i < n; i++) {
            int current = nums[i];
            if(nums[i] >= nums[i - 1]) {
                currentLength++;
            } else {
                max = Math.max(max, currentLength + 1);
            if(prevLength[0] > 0 && currentStart - prevLength[0] < 2
        && nums[currentStart] >= nums[prevLength[0]-1]) {
                    max = Math.max(
                        max, currentLength + prevLength[1]);
                } // replace last number of the previous
        if(currentLength >= 2 &&
         nums[currentStart + 1] >= nums[prevLength[0]]) {
                    max = Math.max(
                        max, currentLength + prevLength[1]);
                } // replace first number of the current
                prevLength[0] = i - 1;
                prevLength[1] = currentLength;
                currentLength = 1;
                currentStart = i;
            }
        }
        max = Math.max(max, currentLength + 1);
            if(prevLength[0] > 0 && currentStart - prevLength[0] < 2
        && nums[currentStart] >= nums[prevLength[0]-1]) {
                    max = Math.max(
                        max, currentLength + prevLength[1]);
                } // replace last number of the previous
        if(currentLength >= 2 &&
         nums[currentStart + 1] >= nums[prevLength[0]]) {
                    max = Math.max(
                        max, currentLength + prevLength[1]);
                } // replace first number of the current
        return Math.min(n, max);
    }
}
