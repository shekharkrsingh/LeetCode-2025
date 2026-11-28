class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int cnt = 0;
        int max = 0;
        int start = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                cnt++;
            }
            if (cnt > k) {
                if (nums[start] == 0) {
                    cnt--;
                }
                start++;
            }
            max = Math.max(max, i - start + 1);
        }
        return max;
    }
}