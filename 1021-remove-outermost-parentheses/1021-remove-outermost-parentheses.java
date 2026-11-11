class Solution {
    public String removeOuterParentheses(String s) {
        ArrayList<Character> list = new ArrayList<>();
        int x = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (x > 0) list.add(c);
                x++;
            } else {
                x--;
                if (x > 0) list.add(c);
            }
        }

        StringBuilder y = new StringBuilder();
        for (char c : list) y.append(c);
        return y.toString();
    }
}
