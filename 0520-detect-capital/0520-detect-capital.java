
class Solution {
    public boolean detectCapitalUse(String word) {

        int upper = 0;
        int lower = 0;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) >= 'A' && word.charAt(i) <= 'Z') {
                upper++;
            } else {
                lower++;
            }
        }

        if (upper == word.length() || lower == word.length()) {
            return true;
        }

        if (word.charAt(0) >= 'A' && word.charAt(0) <= 'Z' && lower == word.length() - 1) {
            return true;
        }

        return false;
    }
}
