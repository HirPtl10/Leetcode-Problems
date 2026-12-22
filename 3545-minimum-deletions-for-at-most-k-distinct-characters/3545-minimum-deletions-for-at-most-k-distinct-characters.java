class Solution {
    public int minDeletion(String s, int k) {
        HashSet<Character> hs = new HashSet<>();
        HashMap<Character, Integer> hm = new HashMap<>();

        for(char c: s.toCharArray()) {
            hs.add(c);
            hm.put(c, hm.getOrDefault(c, 0) + 1);
        }

        if(hs.size() <= k) {
            return 0;
        }

        int arr[] = new int[hm.size()];
        int idx = 0;
        for(char c: hm.keySet()) {
            arr[idx++] = hm.get(c);
        }

        Arrays.sort(arr);
        idx = 0;
        int removed = 0;
        int diff = hs.size() - k;
        for(int i = 0; i < diff; i++) {
            removed += arr[i];
        }

        return removed;
    }
}