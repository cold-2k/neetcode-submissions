class Solution {
    public boolean hasDuplicate(int[] nums) {
        var map = new HashSet<Integer>();

        for (int x: nums) {
            // if x exists in map, return true
            if (map.contains(x)) return true;

            // if x does not exist in map, add to map
            map.add(x);
        }

        return false;
    }
}