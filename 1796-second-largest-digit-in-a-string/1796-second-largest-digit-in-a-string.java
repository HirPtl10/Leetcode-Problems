class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> ts = new TreeSet<>(); 
        for(char c: s.toCharArray()) {
            if(Character.isDigit(c)) {
                ts.add(c - '0');
            }
        }
        ts.pollLast();
        return (ts.size() == 0) ? -1 : ts.last();
    }
}