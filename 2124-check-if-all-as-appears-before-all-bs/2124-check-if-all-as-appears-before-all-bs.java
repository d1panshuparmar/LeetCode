class Solution {
    public boolean checkString(String s) {
        boolean flag = true;
        boolean fg = true;
        for(int i = 0; i < s.length() ; i++){
            if(s.charAt(i) == 'b') fg = false;
            if(!fg && s.charAt(i) == 'a') flag = false;
        }
        return flag;
    }
}