class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs.length < 2) {
            List<String> list = new ArrayList<>();
            if (strs.length == 1) list.add(strs[0]);
            List<List<String>> sol = new ArrayList<>();
            sol.add(list);
            return sol;
        }
        List<List<String>> sol = new ArrayList<>();
        int[] check = new int[strs.length];

        for (int i = 0; i < strs.length; i++) {
            if (check[i] != 0) continue;
            List<String> anagList = new ArrayList<>();
            anagList.add(strs[i]);
            check[i] = 1;
            for (int j = i + 1; j < strs.length; j++) {
                if (isAnagram(strs[i], strs[j])) {
                    if (check[j] != 0) continue;
                    anagList.add(strs[j]);
                    check[j] = 1;
                }
            }
            System.out.println(sol);

            sol.add(anagList);
        } 
        return sol;
    }

    public boolean isAnagram(String s, String t) {
        int[] charStore = new int[128];

        for (int i = 0; i < s.length(); i++) {
            charStore[s.charAt(i) - '0']++;
        }

        for (int j = 0; j < t.length(); j++) {
            charStore[t.charAt(j) - '0']--;
        }

        for (int check : charStore) {
            if (check != 0) return false;
        }

        return true;
    }
}
