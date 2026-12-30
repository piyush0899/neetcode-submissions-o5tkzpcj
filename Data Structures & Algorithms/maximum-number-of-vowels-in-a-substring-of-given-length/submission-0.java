
class Solution {
    public int maxVowels(String s, int k) {
            int count = 0;
                    int maxVowels = 0;

                            // Calculate vowels in the first window
                                    for (int i = 0; i < k; i++) {
                                                if (isVowel(s.charAt(i))) {
                                                                count++;
                                                                            }
                                                                                    }

                                                                                            maxVowels = count;

                                                                                                    // Slide the window
                                                                                                            for (int right = k; right < s.length(); right++) {

                                                                                                                        // Remove the outgoing character
                                                                                                                                    if (isVowel(s.charAt(right - k))) {
                                                                                                                                                    count--;
                                                                                                                                                                }

                                                                                                                                                                            // Add the incoming character
                                                                                                                                                                                        if (isVowel(s.charAt(right))) {
                                                                                                                                                                                                        count++;
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                maxVowels = Math.max(maxVowels, count);

                                                                                                                                                                                                                                            // Maximum possible answer is k
                                                                                                                                                                                                                                                        if (maxVowels == k) {
                                                                                                                                                                                                                                                                        return k;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                    return maxVowels;
                                                                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                                                            private boolean isVowel(char ch) {
                                                                                                                                                                                                                                                                                                                    return ch == 'a' || ch == 'e' || ch == 'i'
                                                                                                                                                                                                                                                                                                                                || ch == 'o' || ch == 'u';
                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                    