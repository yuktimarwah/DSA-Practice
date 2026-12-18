class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int n = s.length();

        if (n == 0 || n == 1) return n;

        int maxLen = 0;

        HashSet<Character> set = new HashSet<>();

        int l = 0;

        for (int r = 0; r < n; r++) {

            while (set.contains(s.charAt(r))) {

                set.remove(s.charAt(l));
                l++;

            }

            set.add(s.charAt(r));

            maxLen = Math.max(maxLen, r - l + 1);

        }

        return maxLen;
    }
}
