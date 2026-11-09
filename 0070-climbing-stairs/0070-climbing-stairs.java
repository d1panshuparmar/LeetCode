class Solution {
    public int climbStairs(int n) {
        int prev = 2;
        int curr = 3;
        int ans = 0;
        if( n <= 3) return n;
        if(n == 4) return n + 1;
    for(int i = 4; i < n; i++){
        ans = prev;
        prev = curr;
        curr = prev + ans;
        ans = prev + curr;
    }
    return ans;
    }
}
