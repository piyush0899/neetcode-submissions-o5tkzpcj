
class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {

        Arrays.sort(tokens);

        int left = 0;
        int right = tokens.length - 1;

        int score = 0;
        int maxScore = 0;

        while (left <= right) {

            // Case 1: Buy the smallest token using power
            if (power >= tokens[left]) {

                power = power - tokens[left];

                score++;

                left++;

                // Update maximum score
                maxScore = Math.max(maxScore, score);
            }

            // Case 2: Sell the largest token to gain power
            else if (score > 0) {

                power = power + tokens[right];

                score--;

                right--;
            }

            // Cannot perform either operation
            else {
                break;
            }
        }

        return maxScore;
    }
}
