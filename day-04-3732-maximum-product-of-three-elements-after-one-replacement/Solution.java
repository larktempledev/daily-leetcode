class Solution {
    public long maxProduct(int[] nums) {
        long res = 0;
        int n = nums.length;

        int firstMin = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        int first = 0;
        int second = 0;

        for(int i = 0; i < n; i++) {
            if(nums[i] > firstMax) {
                secondMax = firstMax;
                firstMax = nums[i];
            } else if(nums[i] > secondMax) {
                secondMax = nums[i];
            }
            if(nums[i] < firstMin) {
                secondMin = firstMin;
                firstMin = nums[i];
            } else if(nums[i] < secondMin) {
                secondMin = nums[i];
            }
        }

        if(Math.abs(firstMin) > Math.abs(firstMax)) {
            first = firstMin;
            if(Math.abs(secondMin) > Math.abs(firstMax)) {
                second = secondMin;
            } else {
                second = firstMax;
            }
        } else {
            first = firstMax;
            if(Math.abs(firstMin) > Math.abs(secondMax)) {
                second = firstMin;
            } else {
                second = secondMax;
            }
        }
        res = (long) first * second;
        if(res > 0) {
            res = (long) res * 100_000;
        } else {
            res = (long) res * -100_000;
        }
        return res;
    }
}
