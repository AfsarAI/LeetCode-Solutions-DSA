class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int m = s.length();

        int i = 0;
        for(int j = 0; j < n; j++){
            String sw = words[j];
            int k = 0;
            int lenSW = sw.length();
            while(i < m && k < lenSW){
                if(s.charAt(i) != sw.charAt(k)) return false;
                i++;
                k++;
            }
            if(i == m && k == lenSW) return true;
        }
        return false;
    }
}