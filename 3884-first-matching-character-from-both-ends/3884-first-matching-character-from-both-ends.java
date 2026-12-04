class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int min = n + 1;
        for(int i = 0; i < n; i++){
             if(s.charAt(i) == s.charAt(n - i - 1)){
                min = Math.min(min, i);
             }
        }
      return min == n + 1 ? -1 : min;
    }
}