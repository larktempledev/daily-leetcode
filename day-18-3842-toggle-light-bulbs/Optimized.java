class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // off initially
        // even - off 
        // odd - on
        int[]b = new int[101]; 
        List<Integer> res = new ArrayList<>();
        for(int bulb : bulbs) {
            b[bulb]++;
        }
        int index = 0;
        for(int bulb : b) {
            if(bulb % 2 != 0) {
                res.add(index);
            }
            index++;
        }
        return res;
    }
}
