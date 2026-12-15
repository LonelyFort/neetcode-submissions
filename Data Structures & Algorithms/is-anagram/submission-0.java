class Solution {
    public boolean isAnagram(String s, String t) {
        int[] charStore = new int[128];

        for (int i = 0; i < s.length(); i++) {
            int store = s.charAt(i) - '0';
            charStore[store]++;
        }

        for (int j = 0; j < t.length(); j++) {
            int delete = t.charAt(j) - '0';
            charStore[delete]--;
        }

        for (int check : charStore) {
            if (check != 0) return false;
        }
        return true;
    }
}
