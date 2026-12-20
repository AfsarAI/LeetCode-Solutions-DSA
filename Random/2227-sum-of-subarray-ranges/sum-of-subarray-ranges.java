class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;
        for(int i = 0; i < n; i++){
            long min = nums[i];
            long max = nums[i];
            long range = max - min;
            for(int j = i; j < n; j++){
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                range = max - min;
                ans += range;
            }
        }
        return ans;
    }
}