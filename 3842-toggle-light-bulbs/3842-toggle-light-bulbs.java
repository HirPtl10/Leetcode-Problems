class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> hm = new HashMap<>();

        for(int num: bulbs) {
            hm.put(num, hm.getOrDefault(num, 0) + 1);
        }
        List<Integer> ans = new ArrayList<>();

        for(int key: hm.keySet()) {
            if(hm.get(key) % 2 != 0) {
                ans.add(key);
            }
        }

        Collections.sort(ans);

        return ans;
    }
}