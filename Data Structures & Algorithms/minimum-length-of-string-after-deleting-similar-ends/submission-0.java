
class Solution {
    public int minimumLength(String s) {
            int left = 0;
                    int right = s.length() - 1;

                            while (left < right && s.charAt(left) == s.charAt(right)) {
                                        char ch = s.charAt(left);

                                                    // Remove all occurrences of ch from the left
                                                                while (left <= right && s.charAt(left) == ch) {
                                                                                left++;
                                                                                            }

                                                                                                        // Remove all occurrences of ch from the right
                                                                                                                    while (left <= right && s.charAt(right) == ch) {
                                                                                                                                    right--;
                                                                                                                                                }
                                                                                                                                                        }

                                                                                                                                                                return right - left + 1;
                                                                                                                                                                    }
                                                                                                                                                                    }

                                                                                                                                                                    