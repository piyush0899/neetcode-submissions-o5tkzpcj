
class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {

        int sum = 0;
        int count = 0;

        // Calculate sum of first window
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        // Check first window
        if (sum >= k * threshold) {
            count++;
        }

        // Sliding window
        for (int i = k; i < arr.length; i++) {

            // Remove outgoing element
            sum = sum - arr[i - k];

            // Add incoming element
            sum = sum + arr[i];

            // Check current window
            if (sum >= k * threshold) {
                count++;
            }
        }

        return count;
    }
}
