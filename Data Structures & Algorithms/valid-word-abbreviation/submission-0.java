
class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {

        int i = 0; // Pointer for word
        int j = 0; // Pointer for abbr

        while (i < word.length() && j < abbr.length()) {

            // If current character is a digit
            if (Character.isDigit(abbr.charAt(j))) {

                // Leading zero is not allowed
                if (abbr.charAt(j) == '0') {
                    return false;
                }

                int number = 0;

                // Read the complete number
                while (j < abbr.length() &&
                       Character.isDigit(abbr.charAt(j))) {

                    number = number * 10 + (abbr.charAt(j) - '0');
                    j++;
                }

                // Skip characters in word
                i = i + number;

            } else {

                // Characters must match
                if (word.charAt(i) != abbr.charAt(j)) {
                    return false;
                }

                i++;
                j++;
            }
        }

        // Both strings must be completely traversed
        return i == word.length() && j == abbr.length();
    }
}
