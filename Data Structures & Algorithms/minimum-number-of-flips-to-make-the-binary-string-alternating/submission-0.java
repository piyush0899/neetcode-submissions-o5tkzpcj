
class Solution {
    public int minFlips(String s) {

        int n = s.length();

        int ans = Integer.MAX_VALUE;

        int diff1 = 0; // Mismatches with 010101...
        int diff2 = 0; // Mismatches with 101010...

        for (int i = 0; i < 2 * n; i++) {

            char ch = s.charAt(i % n);

            char expected1 = (i % 2 == 0) ? '0' : '1';
            char expected2 = (i % 2 == 0) ? '1' : '0';

            if (ch != expected1) diff1++;
            if (ch != expected2) diff2++;

            // Keep window size at most n
            if (i >= n) {

                char old = s.charAt((i - n) % n);

                char oldExpected1 =
                    ((i - n) % 2 == 0) ? '0' : '1';

                char oldExpected2 =
                    ((i - n) % 2 == 0) ? '1' : '0';

                if (old != oldExpected1) diff1--;
                if (old != oldExpected2) diff2--;
            }

            // Check only windows of size n
            if (i >= n - 1) {
                ans = Math.min(ans, Math.min(diff1, diff2));
            }
        }

        return ans;
    }
}
