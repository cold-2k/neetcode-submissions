class Solution {
    public int missingNumber(int[] nums) {
        int summ = 0;
        for (int x: nums) {
            summ += x;
        }

        int expectedSum = ((nums.length) * (nums.length + 1)) / 2;

        return expectedSum - summ;
    }
}
