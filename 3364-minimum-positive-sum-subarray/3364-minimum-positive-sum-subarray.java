class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int sum = Integer.MAX_VALUE;
        for(int range = l; range <= r; range++){
            for(int i = 0; i <= nums.size() - range; i++ ){
                int x = 0;
                for(int j = i; j < i + range ; j++){
                    x += nums.get(j);
                }if(x > 0) sum = Math.min(sum, x);
                
            }
        }
        return sum == Integer.MAX_VALUE ? -1 : sum;
    }
}