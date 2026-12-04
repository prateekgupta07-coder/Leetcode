class Solution {
    public int findShortestSubArray(int[] nums) {

        int[] freq = new int[50001];
        int[] first = new int[50001];
        int[] last = new int[50001];

        int degree = 0;
        int ans = nums.length;

        for (int i = 0; i < nums.length; i++) {

            int count = nums[i];

            if (freq[count] == 0) {
                first[count] = i;
            }

            freq[count]++;
            last[count] = i;

            if (freq[count] > degree) {
                degree = freq[count];
            }
        }

        for (int i = 0; i < 50001; i++) {

            if (freq[i] == degree) {
                ans = Math.min(ans, last[i] - first[i] + 1);
            }
        }

        return ans;
    }
}