class Solution {
    public long subArrayRanges(int[] nums) {
        long res = 0;

        for(int i = 0; i < nums.length; i++) {
            int min = nums[i];
            int max = nums[i];
            for(int j = i; j < nums.length; j++) {
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);
                res += (long) max - min;
            }
        }
        return res;
    }

}
