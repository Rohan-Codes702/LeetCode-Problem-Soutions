class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder();
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                str.append(ch);
            } else {
                int no = ch - '0';
                str.append((char) (s.charAt(i - 1) + no));
            }
        }
        return str.toString();
    }
}