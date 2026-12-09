class Solution {
    public int countMatchingSubarrays(int[] nums, int[] pattern) {
        int n = nums.length;
        int m = pattern.length;
        Boolean match = false;
        int count = 0;
        for(int i = 0; i < n-m; i++){
            for(int j = 0; j < m; j++){
                if(pattern[j] == 1 && nums[i+j+1] > nums[i+j]){
                    match = true;
                }else if(pattern[j] == 0 && nums[i+j+1] == nums[i+j]){
                    match = true;
                }else if(pattern[j] == -1 && nums[i+j+1] < nums[i+j]){
                    match = true;
                }else{
                    match = false;
                    break;
                }
            }
            if(match) count++;
        }
        return count;
    }
}