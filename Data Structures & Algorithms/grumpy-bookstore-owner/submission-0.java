
class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {

            int satisfied = 0;
                    int extra = 0;
                            int maxExtra = 0;

                                    // Initially, count already satisfied customers
                                            for (int i = 0; i < customers.length; i++) {

                                                        if (grumpy[i] == 0) {
                                                                        satisfied += customers[i];
                                                                                    }
                                                                                            }

                                                                                                    // First window
                                                                                                            for (int i = 0; i < minutes; i++) {

                                                                                                                        if (grumpy[i] == 1) {
                                                                                                                                        extra += customers[i];
                                                                                                                                                    }
                                                                                                                                                            }

                                                                                                                                                                    maxExtra = extra;

                                                                                                                                                                            // Sliding window
                                                                                                                                                                                    for (int right = minutes; right < customers.length; right++) {

                                                                                                                                                                                                // Add new element
                                                                                                                                                                                                            if (grumpy[right] == 1) {
                                                                                                                                                                                                                            extra += customers[right];
                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                    // Remove outgoing element
                                                                                                                                                                                                                                                                int left = right - minutes;

                                                                                                                                                                                                                                                                            if (grumpy[left] == 1) {
                                                                                                                                                                                                                                                                                            extra -= customers[left];
                                                                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                                                                    maxExtra = Math.max(maxExtra, extra);
                                                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                                                    return satisfied + maxExtra;
                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                        