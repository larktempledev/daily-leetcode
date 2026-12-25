import java.util.BitSet;

class Solution {
    int res = 0;
    BitSet button2;
    BitSet button3;
    BitSet button4;
    HashSet<BitSet> states;
    HashMap<BitSet,boolean[]> memo;
    public int flipLights(int n, int presses) {
        // Button 1: ~
        // Button 2: Flips even
        // Button 3: Flips odd
        // Button 4: Flips j = 3k + 1 where k = 0, 1, 2, ... (i.e., 1, 4, 7, 10, ...).
        if(presses == 0) return 1;
        if(n == 1) return 2;
        BitSet set = new BitSet(n);
        button2 = new BitSet(n);
        button3 = new BitSet(n);
        button4 = new BitSet(n);
        states = new HashSet<>();
        memo = new HashMap<>();
        int j = 0;
        for(int i = 1; i <= n; i++) {
            if(i % 2 == 0) { // button 2
                button2.set(i);
            } else { // button 3
                button3.set(i);
            }
            if(i % (3 * j + 1) == 0) { //button 4
                j++;
                button4.set(i);
            }
        }
        check(set, 0, presses, n);
        return states.size();
    }
    private void check(BitSet set, int pressesCurrent, int presses, int n) {
        if(pressesCurrent == presses) {
            states.add((BitSet) set.clone());
            return;
        }
        boolean[]seen = memo.get(set);
        if(seen != null && seen[pressesCurrent]) {
            return;
        }
        if(seen == null) {
            seen = new boolean[presses + 1];
            memo.put((BitSet) set.clone(), seen);
        }

        seen[pressesCurrent] = true;

        set.flip(1, n+1);
        check(set, pressesCurrent+1, presses, n);
        set.flip(1, n+1);

        set.xor(button2);
        check(set, pressesCurrent+1, presses, n);
        set.xor(button2);

        set.xor(button3);
        check(set, pressesCurrent+1, presses, n);
        set.xor(button3);

        set.xor(button4);
        check(set, pressesCurrent+1, presses, n);
        set.xor(button4);
    }
}
