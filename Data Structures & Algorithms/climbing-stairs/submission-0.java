class Solution {
    public int climbStairs(int n) {
        int a = 0, b = 1;

        while (n > 0) {
            int temp = a;
            a = b;
            b = b + temp;

            n--;
        }

        return b;
    }
}
