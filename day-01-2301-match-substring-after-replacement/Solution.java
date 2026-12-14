class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean found = false;
        Map<Character, Set<Character>> dict = new HashMap<>();
        for(char[] c : mappings) {
            dict.computeIfAbsent(c[0], x -> new HashSet<>()).add(c[1]);
        }
        for(int i = 0; i <= s.length() - sub.length(); i++) {
            boolean interrupted = false; // false
            int idx = i; // 3
            for(int j = 0; j < sub.length(); j++) {
                char current = sub.charAt(j);
                char goal = s.charAt(idx);
                // if(idx == s.length() - sub.length())System.out.println(current + " " + goal);
                if(current == goal) { // 7 t
                    idx++; // 4 6
                } else {
                    if(!dict.containsKey(current)) {
                        interrupted = true;
                        break;
                    }
                    Set<Character> options = dict.get(current); // 3
                    if(options.contains(goal)) {
                        idx++; // 5
                    } else {
                        interrupted = true;
                        break;
                    }
                }
            }
            if(!interrupted) {
                found = true;
            }
        }
        return found;
    }
}
