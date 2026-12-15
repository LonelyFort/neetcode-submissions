class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder res = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c) || Character.isDigit(c))
                res.append(c);   
        }
        s = res.toString().toLowerCase();
        int pt1 = 0;
        int pt2 = s.length() - 1;

        while (pt2 > pt1) {
            System.out.println(s.charAt(pt1));
            System.out.println(s.charAt(pt2));
            if (s.charAt(pt1) != s.charAt(pt2)) return false;
            pt2--;
            pt1++;
        }
        return true;
    }
}
