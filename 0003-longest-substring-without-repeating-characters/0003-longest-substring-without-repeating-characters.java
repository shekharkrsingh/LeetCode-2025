class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        Map<Character, Integer> map = new HashMap<>();
        int maxLength = 0;
        int start = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (map.containsKey(ch) && map.get(ch) >= start) {
                maxLength = Math.max(maxLength, i - start);
                start = map.get(ch) + 1;
            }
            map.put(ch, i);
        }

        return Math.max(maxLength, n - start);
    }
}