class Solution {
    public String replaceDigits(String s) {
        char [] arr = s.toCharArray();
        for(int i = 1; i < arr.length; i = i + 2){
            int x = arr[i - 1];
            arr[i] =(char) (x + (arr[i] - '0'));
        }
        return s = new String(arr);
    }
}