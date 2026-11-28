class Solution {
public:
    int numberOfSubstrings(string s) {
        int n = s.length();
        int arr[3];
        int start = 0;
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            char ch = s[i];
            arr[ch - 'a']++;
            while (arr[0] > 0 && arr[1] > 0 && arr[2] > 0) {
                arr[s[start] - 'a']--;
                start++;
            }
            cnt += start;
        }
        return cnt;
    }
};