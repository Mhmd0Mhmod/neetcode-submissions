class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        int freqa[] = new int[26];
        int freqb[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freqa[(int) s.charAt(i) - 'a']++;
            freqb[(int) t.charAt(i) - 'a']++;
        }
        for (int i = 0; i < freqb.length; i++) {
            if (freqa[i] != freqb[i])
                return false;
        }
        return true;
    }
}
