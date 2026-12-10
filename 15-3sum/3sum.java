import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < n - 2; i++) {
            // Pehle element ka duplicate skip karein
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i] > 0) {
                break;
            }

            for (int j = i + 1; j < n - 1; j++) {
                // Doosre element ka duplicate skip karein
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                int needed = -(nums[i] + nums[j]);
                // Agar needed nums[j] se chhota hai, toh sorted order (i <= j <= k) break hoga
                if (needed < nums[j]) {
                    break;
                }

                // j + 1 se n - 1 ke beech binary search karein
                if (exists(nums, j + 1, n - 1, needed)) {
                    res.add(Arrays.asList(nums[i], nums[j], needed));
                }
            }
        }

        return res;
    }

    private boolean exists(int[] nums, int left, int right, int target) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return true;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}