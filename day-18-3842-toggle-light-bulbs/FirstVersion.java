class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // -1 not in arr
        // 1 off
        // 2 on
        int[]b = new int[101]; 
        List<Integer> res = new ArrayList<>();
        Arrays.fill(b, -1);
        for(int bulb : bulbs) {
            b[bulb] = 1;
        }
        for(int bulb : bulbs) {
            b[bulb] = (b[bulb] == 1) ? 2 : 1;
        }
        int index = 0;
        for(int bulb : b) {
            if(bulb == 2) {
                res.add(index);
            }
            index++;
        }
        return res;
    }
}
