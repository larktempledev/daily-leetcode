class Solution {
    public long subArrayRanges(int[] nums) {
        long res = 0;
        TreeMap<Integer, List<Integer>> map = new TreeMap<>();
        for(int i = 0; i < nums.length; i++) {
            map.putIfAbsent(nums[i], new ArrayList<>());
            map.get(nums[i]).add(i);
            for(int j = i; j < nums.length; j++) {
                map.putIfAbsent(nums[j], new ArrayList<>());
                map.get(nums[j]).add(j);
                res += findDiff(map);
            }
            map = new TreeMap<>();
        }
        return res;
    }

    private int findDiff(TreeMap<Integer, List<Integer>> map) {
        int min = map.firstKey();
        int max = map.lastKey();
        return max - min;
    }
}
