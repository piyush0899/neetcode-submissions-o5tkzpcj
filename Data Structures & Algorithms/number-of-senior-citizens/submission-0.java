
class Solution {
    public int countSeniors(String[] details) {

        int count = 0;

        for (int i = 0; i < details.length; i++) {

            // Extract age from index 11 to 12
            String ageString = details[i].substring(11, 13);

            // Convert String age into Integer
            int age = Integer.parseInt(ageString);

            // Check if age is strictly greater than 60
            if (age > 60) {
                count++;
            }
        }

        return count;
    }
}
