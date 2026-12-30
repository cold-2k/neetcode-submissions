class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1, j = n - 1;
        int last = n + m - 1;

        while (j > -1) {
            if (i > -1 && nums1[i] > nums2[j])
                nums1[last--] = nums1[i--];
            else
                nums1[last--] = nums2[j--];    
        }
    }
}