
import java.util.*;

class Solution {
    public long dividePlayers(int[] skill) {

            Arrays.sort(skill);

                    int left = 0;
                            int right = skill.length - 1;

                                    int totalSum = 0;

                                            for (int s : skill) {
                                                        totalSum += s;
                                                                }

                                                                        int target = totalSum / (skill.length / 2);

                                                                                if (totalSum % (skill.length / 2) != 0) {
                                                                                            return -1;
                                                                                                    }

                                                                                                            long chemistry = 0;

                                                                                                                    while (left < right) {

                                                                                                                                int sum = skill[left] + skill[right];

                                                                                                                                            if (sum != target) {
                                                                                                                                                            return -1;
                                                                                                                                                                        }

                                                                                                                                                                                    chemistry += (long) skill[left] * skill[right];

                                                                                                                                                                                                left++;
                                                                                                                                                                                                            right--;
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                            return chemistry;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                
