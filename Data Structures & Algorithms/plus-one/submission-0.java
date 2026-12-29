class Solution {
    public int[] plusOne(int[] digits) {
        int i = digits.length - 1, carry = 1;
        while (carry == 1 && i >= 0) {
            digits[i] += 1;

            if (digits[i] == 10) {
                digits[i] = 0;
            } else {
                carry = 0;
            }

            i--;
        }

        if (carry == 1) {
            int[] res = new int[digits.length + 1];
            res[0] = 1; 
            System.arraycopy(digits, 0, res, 1, digits.length);
            return res;
        }

        return digits;
    }
}
