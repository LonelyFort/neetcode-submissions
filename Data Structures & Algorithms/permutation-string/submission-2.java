class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        HashMap<Character, Integer> counts1 = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            counts1.put(s1.charAt(i), counts1.getOrDefault(s1.charAt(i), 0) + 1);
        }

        int windowSize = s1.length();
        
        for (int r = s1.length() - 1; r < s2.length(); r++) {
            HashMap<Character, Integer> countW = new HashMap<>();
            for (int l = r; l > (r - windowSize); l--) {
                countW.put(s2.charAt(l), countW.getOrDefault(s2.charAt(l), 0) + 1);
            }

            if (countW.equals(counts1)) {
                return true;
            }
        }

        return false;
    }
}