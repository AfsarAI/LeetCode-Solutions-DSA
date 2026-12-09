class Solution {
    public int countMatchingSubarrays(int[] nums, int[] pattern) {
        int n = nums.length;
        int m = pattern.length;
        
        int[] numsPattern = new int[n - 1];
        for(int i = 0; i < n - 1; i++){
            if(nums[i + 1] > nums[i]) numsPattern[i] = 1;
            else if(nums[i + 1] < nums[i]) numsPattern[i] = -1;
            else numsPattern[i] = 0;
        }

        int[] lps = new int[m];
        lps[0] = 0;
        int lp = 0;
        int i = 1;
        while(i < m){
            if(pattern[i] == pattern[lp]){
                lp++;
                lps[i] = lp;
                i++;
            } else {
                if(lp != 0) lp = lps[lp - 1];
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        int k = 0;
        int j = 0;
        int ans = 0;
        while(k < numsPattern.length){
            if(numsPattern[k] == pattern[j]){
                k++;
                j++;
            } else {
                if(j != 0){
                    j = lps[j - 1];
                } else {
                    k++;
                }
            }
            if(j == m){
                ans++;
                j = lps[j - 1];
            }
        }
        return ans;
    }
}