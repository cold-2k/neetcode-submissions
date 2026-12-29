class Solution {
    public int removeElement(int[] nums, int val) {
        int left=0, right=nums.length-1;
        while (left <= right) {
            if (nums[left] != val) {
                left++;
            } else {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                right--;
            }
        }

        return left;
    }
}