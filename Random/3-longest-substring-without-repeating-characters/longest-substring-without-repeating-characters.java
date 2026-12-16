class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        // if(n == 1) return 1;
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int len = 0;
        for(int right = 0; right < n; right++){
            char c = s.charAt(right);

            if(map.containsKey(c) && map.get(c) >= left){
                left = map.get(c) +1;
            }

            map.put(c, right);
            len = Math.max(len, (right - left) +1 );
        }
        return len;
    }
}