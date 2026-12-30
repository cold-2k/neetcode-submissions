class Solution {
    public boolean lemonadeChange(int[] bills) {
        int[] freq = {0,0};

        for (int x: bills) {
            if (x == 5) {
                freq[0]++;
            } else if (x == 10) {
                if (freq[0] > 0) {
                    freq[0]--;
                    freq[1]++;
                } else {
                    return false;
                }
            } else {
                if ((freq[0] > 0 && freq[1] > 0)) {
                    freq[0]--;
                    freq[1]--;
                } else if (freq[0] > 2) {
                    freq[0] -= 3;
                } else {
                    return false;
                }
            }
        }

        return true;
    }
}