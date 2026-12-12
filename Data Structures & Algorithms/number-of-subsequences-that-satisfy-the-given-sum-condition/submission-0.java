class Solution {

    public int numSubseq(int[] nums, int target) {

        int MOD = 1000000007;

        Arrays.sort(nums);

        int n = nums.length;

        // Precompute powers of 2
        int[] power = new int[n];

        power[0] = 1;

        for (int i = 1; i < n; i++) {
            power[i] = (power[i - 1] * 2) % MOD;
        }

        int left = 0;
        int right = n - 1;

        int count = 0;

        while (left <= right) {

            // Check minimum + maximum
            if (nums[left] + nums[right] <= target) {

                // All combinations between left and right are valid
                count = (count + power[right - left]) % MOD;

                left++;

            } else {

                // Maximum is too large
                right--;
            }
        }

        return count;
    }
}
