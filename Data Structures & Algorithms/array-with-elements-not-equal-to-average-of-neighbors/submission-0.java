
class Solution {
    public int[] rearrangeArray(int[] nums) {

        // Step 1: Sort the array
        Arrays.sort(nums);

        // Step 2: Swap adjacent elements
        for (int i = 0; i < nums.length - 1; i += 2) {

            int temp = nums[i];

            nums[i] = nums[i + 1];

            nums[i + 1] = temp;
        }

        return nums;
    }
}
