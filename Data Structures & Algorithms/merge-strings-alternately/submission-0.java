class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i = 0, j = 0;
        var res = new StringBuilder();
        
        while (i < word1.length() && j < word2.length()) {
            res.append(word1.charAt(i));
            res.append(word2.charAt(j));
            i++; j++;
        }

        res.append(
            i != word1.length()
            ? word1.substring(i, word1.length())
            : word2.substring(j, word2.length())
        );
        
        return res.toString();
    }
}