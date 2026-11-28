class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        int[] arr = new int[3];
        int start = 0;
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            arr[ch - 'a']++;
            while (arr[0] > 0 && arr[1] > 0 && arr[2] > 0) {
                arr[s.charAt(start) - 'a']--;
                start++;
            }
            cnt += start;
        }
        return cnt;
    }
}