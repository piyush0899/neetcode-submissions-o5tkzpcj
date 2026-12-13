
class Solution {
    public int minimumRecolors(String blocks, int k) {

        int whiteCount = 0;

        // Count white blocks in the first window
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                whiteCount++;
            }
        }

        int minOperations = whiteCount;

        // Sliding window
        for (int i = k; i < blocks.length(); i++) {

            // Remove the outgoing character
            if (blocks.charAt(i - k) == 'W') {
                whiteCount--;
            }

            // Add the incoming character
            if (blocks.charAt(i) == 'W') {
                whiteCount++;
            }

            // Update minimum operations
            minOperations = Math.min(minOperations, whiteCount);
        }

        return minOperations;
    }
}
