class Solution {
    public String longestCommonPrefix(String[] strs) {
        String res = strs[0];
        for (String str: strs) {
            int i = 0;
            while (
                i < str.length()
                && i < res.length()
                && (str.charAt(i) == res.charAt(i))) {
                i++;
            }
            res = res.substring(0,i);
            
            if (res.equals("")) {
                return res;
            }
        }
        return res;
    }
}