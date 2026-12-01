class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        ///ch-'a'; taget se bada aur min diffrece 
        int nxt = 27;
        int diff = 0;
        char fi = 'a'; //becuse the total no of albagets is 26 b only.
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : letters) {
            int difference = (int) ch - target;
            map.put(ch, difference);
        }
        // map se har ek elem lo it shlid be >0 and min of all values wahi hoga nas

        for (int i = 0; i < letters.length; i++) {
            char a = letters[i];
            if (map.containsKey(a) && map.get(a) > 0) {
                diff = Math.min(nxt, map.get(a));
                nxt = diff; // Fix 1: store the minimum found so far, not map.get(a)
            } else {
                continue;
            }
        }

        // Fix 2: if no letter was greater than target, wrap around to letters[0]
        if (nxt == 27) {
            return letters[0];
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == diff) {
                fi = entry.getKey();
                break; // Stop once found
            }
        }
        return fi;
    }
}
