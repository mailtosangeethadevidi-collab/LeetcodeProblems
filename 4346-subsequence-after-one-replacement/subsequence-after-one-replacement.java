class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int slen = s.length();
        int tlen = t.length();
        
        // If s is longer than t, it can never be a subsequence
        if (slen > tlen) return false;
        
        int matched0 = 0; // Characters of s matched with 0 replacements
        int matched1 = 0; // Characters of s matched with at most 1 replacement
        
        for (int i = 0; i < tlen; i++) {
            char tch = t.charAt(i);
            
            // 1. Advance the 1-replacement pointer if tch matches naturally
            if (matched1 < slen && s.charAt(matched1) == tch) {
                matched1++;
            }
            
            // 2. Or use our 1 wildcard replacement on tch to jump ahead from matched0
            matched1 = Math.max(matched1, matched0 + 1);
            
            // If we've matched all characters of s, we're done!
            if (matched1 == slen) {
                return true;
            }
            
            // 3. Advance the 0-replacement pointer if tch matches naturally
            if (matched0 < slen && s.charAt(matched0) == tch) {
                matched0++;
            }
        }
        
        return false;
    }
}
