class Solution {
    public boolean isAnagram(String s, String t) {
        var freq = new int[26];

        for (char c: s.toCharArray()) {
            freq[(int) (c - 'a')]++;
        }

        for (char c: t.toCharArray()) {
            int val = (int) (c-'a');
            if (freq[val] > 0) {
                freq[val]--;
            }
            else {
                return false;
            }
        }

        return Arrays.stream(freq).allMatch(n -> n == 0);
    }
}
