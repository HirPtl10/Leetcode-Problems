class Solution {
    public int findCenter(int[][] edges) {
        int first[] = edges[0];
        int num1 = first[0];
        int num2 = first[1];

        return (num1 == edges[1][0] || num1 == edges[1][1]) ? num1 : num2;
    }
}