class Solution {
    public int longestMonotonicSubarray(int[] nums) {
       int prev = 1;
       int inc = 1;
       int dec = 1;
       for(int i = 1; i < nums.length; i++){
            if(nums[i] > nums[i-1]){
                inc = inc + 1;
                dec = Math.max(inc, dec);
                prev = Math.max(prev, dec);
                dec = 1;
            }else if(nums[i] < nums[i - 1]){
                dec = dec + 1;
                inc = Math.max(inc, dec);
                prev = Math.max(prev, inc);
                inc = 1;
            }else{
                inc = 1;
                dec = 1;
            }
       }
       return prev;
    }
}