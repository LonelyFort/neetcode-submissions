class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> charToFreqMap = new HashMap<>();
        int res = 0;
        int l = 0;
        int maxf = 0;

        for (int r = 0; r < s.length(); r++) {
            charToFreqMap.put(s.charAt(r), charToFreqMap.getOrDefault(s.charAt(r), 0) + 1);
            maxf = Math.max(maxf, charToFreqMap.getOrDefault(s.charAt(r), 0));

            while ((r - l + 1) - maxf > k) {
                charToFreqMap.put(s.charAt(l), charToFreqMap.get(s.charAt(l)) - 1);
                l++;
            }

            res = Math.max(res, r - l + 1);
        }

        return res;
    }
}
