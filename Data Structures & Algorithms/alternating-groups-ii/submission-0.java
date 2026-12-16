
class Solution {
    public int numberOfAlternatingGroups(int[] colors, int k) {

        int n = colors.length;

        int count = 0;
        int alternating = 0;

        // First window: count adjacent different pairs
        for (int i = 1; i < k; i++) {
            if (colors[i] != colors[i - 1]) {
                alternating++;
            }
        }

        // Check first window
        if (alternating == k - 1) {
            count++;
        }

        // Sliding window for remaining starting positions
        for (int start = 1; start < n; start++) {

            // Remove outgoing adjacent pair
            int outgoing = (start - 1) % n;

            if (colors[outgoing] != colors[(outgoing + 1) % n]) {
                alternating--;
            }

            // Add incoming adjacent pair
            int incoming = (start + k - 2) % n;

            if (colors[incoming] != colors[(incoming + 1) % n]) {
                alternating++;
            }

            // Check current window
            if (alternating == k - 1) {
                count++;
            }
        }

        return count;
    }
}
