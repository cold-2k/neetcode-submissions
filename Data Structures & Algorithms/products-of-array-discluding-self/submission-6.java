class Solution {
    public int[] productExceptSelf(int[] nums) {
        /*
        1  2  3  4  5
        1  2  6  24 
        120 60 20 5 5
        */

        // if (nums.length <= 2) {
        //     return nums;
        // }

        // build prefix array
        var prefix = new int[nums.length];
        prefix[0] = prefix[1] = nums[0];
        for (int i = 2; i < nums.length; i++) {
            prefix[i] = prefix[i-1] * nums[i-1];
        }

        // calculate result from right
        int suffix = 1;
        for (int i = prefix.length - 2; i >= 0; i--) {
            suffix *= nums[i+1];
            prefix[i] *= suffix;
        }

        prefix[0] = suffix;
        return prefix;
    }
}  
