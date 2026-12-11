class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // pref[i] = smallest index in t where s[0..i-1] finishes matching (m if impossible)
        int[] pref = new int[n + 1];
        pref[0] = -1;
        int idx = 0;
        for (int i = 0; i < n; i++) {
            while (idx < m && t.charAt(idx) != s.charAt(i)) {
                idx++;
            }
            if (idx < m) {
                pref[i + 1] = idx;
                idx++;
            } else {
                for (int r = i + 1; r <= n; r++) {
                    pref[r] = m;
                }
                break;
            }
        }

        // Already a subsequence with 0 replacements
        if (pref[n] < m) {
            return true;
        }

        // suff[i] = largest index in t from which s[i..n-1] can start matching (-1 if impossible)
        int[] suff = new int[n + 1];
        suff[n] = m;
        idx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (idx >= 0 && t.charAt(idx) != s.charAt(i)) {
                idx--;
            }
            if (idx >= 0) {
                suff[i] = idx;
                idx--;
            } else {
                for (int l = i; l >= 0; l--) {
                    suff[l] = -1;
                }
                break;
            }
        }

        // Replace s[k] using some index x in t strictly between pref[k] and suff[k + 1]
        for (int k = 0; k < n; k++) {
            if (pref[k] < m && suff[k + 1] != -1 && pref[k] + 1 < suff[k + 1]) {
                return true;
            }
        }

        return false;
    }
}