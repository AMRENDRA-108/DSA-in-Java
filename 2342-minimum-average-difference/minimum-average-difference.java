class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long avg1 = leftSum / (i + 1);

            long avg2 = 0;
            if (i < n - 1) {
                long rightSum = totalSum - leftSum;
                avg2 = rightSum / (n - i - 1);
            }

            long diff = Math.abs(avg1 - avg2);
            if (diff == 0) {
                return i;
            }
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}