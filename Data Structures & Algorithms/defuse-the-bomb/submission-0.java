
class Solution {
    public int[] decrypt(int[] code, int k) {

            int n = code.length;
                    int[] result = new int[n];

                            if (k == 0) {
                                        return result;
                                                }

                                                        int windowSum = 0;

                                                                // Calculate initial window sum
                                                                        if (k > 0) {

                                                                                    for (int i = 1; i <= k; i++) {
                                                                                                    windowSum += code[i % n];
                                                                                                                }

                                                                                                                        } else {

                                                                                                                                    for (int i = -1; i >= k; i--) {
                                                                                                                                                    windowSum += code[Math.floorMod(i, n)];
                                                                                                                                                                }
                                                                                                                                                                        }

                                                                                                                                                                                // Sliding window
                                                                                                                                                                                        for (int i = 0; i < n; i++) {

                                                                                                                                                                                                    result[i] = windowSum;

                                                                                                                                                                                                                if (k > 0) {
                                                                                                                                                                                                                                // Remove outgoing element
                                                                                                                                                                                                                                                windowSum -= code[(i + 1) % n];

                                                                                                                                                                                                                                                                // Add incoming element
                                                                                                                                                                                                                                                                                windowSum += code[(i + k + 1) % n];

                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                            // Remove outgoing element
                                                                                                                                                                                                                                                                                                                            windowSum -= code[Math.floorMod(i + k, n)];

                                                                                                                                                                                                                                                                                                                                            // Add incoming element
                                                                                                                                                                                                                                                                                                                                                            windowSum += code[i];
                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                                                                                        return result;
                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                            