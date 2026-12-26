class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] count = new int[101];
        for(int bulb : bulbs){
            count[bulb]++;
        }

        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i <= 100; i++){
            if(count[i] % 2 != 0) ans.add(i);
        }
        
        return ans;
    }
}