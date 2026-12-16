class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int prev = 0;
        int currentStart = 0;
        int max = 0;
        while(currentStart < n) {
            int currentEnd = currentStart+1;
            while(currentEnd < n && 
                nums[currentEnd] >= nums[currentEnd - 1]) {
                currentEnd++;
            }
            int currentLength = currentEnd - currentStart;
            max = Math.max(max, Math.min(n, currentLength + 1));
            if(prev > 0) {
                if(currentStart >=2 &&
                nums[currentStart - 2] <= nums[currentStart]) {
                    max = Math.max(max, currentLength + prev);
                }
                if(currentLength >=2 &&
                nums[currentStart - 1] <= nums[currentStart+1]) {
                    max = Math.max(max, currentLength + prev);
                }
            }
            prev = currentLength;
            currentStart = currentEnd;
        }

        return max;
    }
}
