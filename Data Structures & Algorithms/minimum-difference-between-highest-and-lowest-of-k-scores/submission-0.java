class Solution {
    public int minimumDifference(int[] nums, int k) {

        // If only one student is selected
        if (k == 1) {
            return 0;
        }

        // Sort the scores
        Arrays.sort(nums);

        int minDifference = Integer.MAX_VALUE;

        // Check every window of size k
        for (int i = 0; i <= nums.length - k; i++) {

            // Highest score - Lowest score
            int difference = nums[i + k - 1] - nums[i];

            // Update minimum difference
            minDifference = Math.min(minDifference, difference);
        }

        return minDifference;
    }
}
