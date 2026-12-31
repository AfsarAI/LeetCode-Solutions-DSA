class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int[] edge : edges){
            map.put(edge[0], map.getOrDefault(edge[0], 0) + 1);
            map.put(edge[1], map.getOrDefault(edge[1], 0) + 1);
        }

        int n = map.size();
        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
            if (e.getValue() == n-1) {
                return e.getKey();
            }
        }
        return -1;
    }
}