class Solution {
    public boolean validPalindrome(String s) {
        boolean chance = true;
        int left = 0, right = s.length() - 1;
        
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                if (chance) {
                    return isPal(s, left+1, right) || isPal(s, left, right-1);
                } else {
                    return false;
                }
            } else {
                // normal palindrome check
                left++; right--;
            }
        }

        return true;
    }

    boolean isPal(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++; right--;
        }
        return true;
    }
}