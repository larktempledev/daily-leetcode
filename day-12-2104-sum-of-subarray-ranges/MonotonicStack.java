class Solution {
    public long subArrayRanges(int[] nums) {
        long res = 0;
        int n = nums.length;
        ArrayDeque<Integer>min = new ArrayDeque<>();
        ArrayDeque<Integer>max = new ArrayDeque<>();

        for(int i = 0; i < n; i++) {
            int current = nums[i];
            while(!min.isEmpty() && nums[min.peek()] >= current) {
                int localMin = min.pop();
                int leftBoundaryMin = min.isEmpty() ? -1 : min.peek();
                int len = (localMin - leftBoundaryMin) * (i - localMin);
                // diff = max - min
                // add all max and substract all min
                res -= (long)nums[localMin] * len;
            }
            min.push(i);
            while(!max.isEmpty() && nums[max.peek()] <= current) {
                int localMax = max.pop();
                int leftBoundaryMax = max.isEmpty() ? -1 : max.peek();
                int len = (localMax - leftBoundaryMax) * (i - localMax);
                res += (long)nums[localMax] * len;
            }
            max.push(i);
            res += nums[max.peek()] - nums[min.peek()];
        }
        while(!min.isEmpty()) {
                int localMin = min.pop();
                int leftBoundaryMin = min.isEmpty() ? -1 : min.peek();
                int len = (localMin - leftBoundaryMin) * (n - localMin);
                // diff = max - min
                // add all max and substract all min
                res -= (long)nums[localMin] * len;
            }
        while(!max.isEmpty()) {
            int localMax = max.pop();
            int leftBoundaryMax = max.isEmpty() ? -1 : max.peek();
            int len = (localMax - leftBoundaryMax) * (n - localMax);
            res += (long)nums[localMax] * len;
        }

        return res;
    }

}
