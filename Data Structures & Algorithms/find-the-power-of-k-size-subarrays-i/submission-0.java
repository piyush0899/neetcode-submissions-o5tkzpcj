
class Solution {
    public int[] resultsArray(int[] nums, int k) {

            int n = nums.length;
                    int[] ans = new int[n - k + 1];

                            int count = 1;

                                    for (int i = 0; i < n; i++) {

                                                // Check consecutive increasing sequence
                                                            if (i > 0 && nums[i] == nums[i - 1] + 1) {
                                                                            count++;
                                                                                        } else {
                                                                                                        count = 1;
                                                                                                                    }

                                                                                                                                // Window of size k is formed
                                                                                                                                            if (i >= k - 1) {

                                                                                                                                                            if (count >= k) {
                                                                                                                                                                                ans[i - k + 1] = nums[i];
                                                                                                                                                                                                } else {
                                                                                                                                                                                                                    ans[i - k + 1] = -1;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                return ans;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    