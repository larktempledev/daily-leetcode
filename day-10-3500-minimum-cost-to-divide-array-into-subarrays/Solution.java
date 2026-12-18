class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        int numsCosts[][] = new int[n][2];
        for(int i = 0; i < n; i++) {
            int sumNums = 0;
            int sumCosts = 0;
            for(int j = 0; j <= i; j++) {
                sumNums += nums[j];
                sumCosts += cost[j];
            }
            numsCosts[i][0] = sumNums;
            numsCosts[i][1] = sumCosts;
        }
        long[]bestSaving = new long[n+1]; // savings
        long priceWithNoCut = (long)(numsCosts[n-1][0] + k) * numsCosts[n-1][1]; // no split

        for(int i = n - 2; i >= 0; i--) {
            long costBeforCut = numsCosts[i][1]; // sum cost before i
            long costAfterCut = numsCosts[n-1][1] - costBeforCut; // sum cost after i
            long numsAfterCut = numsCosts[n-1][0] - numsCosts[i][0];
            long saving = costBeforCut * numsAfterCut;
            long penalty = costAfterCut * k;
            bestSaving[i] = saving - penalty;// no more cuts after this
            for(int j = i + 1; j < n - 1; j++) { //try adding cuts
                long numsBetweenIJ = numsCosts[j][0] - numsCosts[i][0];
                long savingsToJ = costBeforCut * numsBetweenIJ;
                long candidate = savingsToJ - penalty + bestSaving[j];
                bestSaving[i] = Math.max(bestSaving[i], candidate);
            }
        }
        long max = 0;
        for(int i = 0; i < n; i++) {
            max = Math.max(max, bestSaving[i]);
        }

        return priceWithNoCut - max;
    }
}
