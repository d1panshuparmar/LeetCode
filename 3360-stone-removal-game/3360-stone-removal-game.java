class Solution {
    public boolean canAliceWin(int n) {
        int i = 10;
        while(true){
            if(n - i < 0 && i%2 == 0 ) return false;
            if(n - i < 0 && i%2 != 0 ) return true;
            n = n - i;
            i = i - 1;
        }
        
    }
}