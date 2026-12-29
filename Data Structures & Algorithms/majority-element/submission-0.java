class Solution {
    public int majorityElement(int[] nums) {
        // moore's voting algo
        int x = nums[0], count = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != x) {
                if (count == 1) {
                    x = nums[i];
                } else {
                    count--;
                }
            } else {
                count++;
            }
        }

        return x;
    }
}