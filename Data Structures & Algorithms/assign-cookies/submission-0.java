
import java.util.Arrays;

class Solution {
    public int findContentChildren(int[] g, int[] s) {

        // Sort both arrays
        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0; // Children pointer
        int j = 0; // Cookies pointer

        int count = 0;

        while (i < g.length && j < s.length) {

            // Check if cookie can satisfy the child
            if (s[j] >= g[i]) {

                // Child is satisfied
                count++;

                // Move to next child
                i++;

                // Cookie is used
                j++;

            } else {

                // Cookie is too small, try next cookie
                j++;
            }
        }

        return count;
    }
}
