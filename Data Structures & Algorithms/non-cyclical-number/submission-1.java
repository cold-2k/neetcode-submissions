class Solution {
    public boolean isHappy(int n) {
        int slow=n, fast=sumOfSquares(n);
        while (slow!=fast) {
            slow = sumOfSquares(slow);
            fast = sumOfSquares(sumOfSquares(fast));
        }

        return fast==1;
    }

    int sumOfSquares(int n) {
        int res = 0;
        while (n > 0) {
            res += Math.pow((n % 10), 2);
            n /= 10;
        }
        return res;
    }
}