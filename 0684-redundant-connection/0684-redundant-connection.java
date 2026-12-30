import java.util.*;

class Solution {

    class Edge {
        int src;
        int dest;

        Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int src = edge[0];
            int dest = edge[1];
            if (isConnectedBFS(graph, n, src, dest)) {
                return edge;
            }
            graph[src].add(new Edge(src, dest));
            graph[dest].add(new Edge(dest, src));
        }

        return new int[0];
    }

    private boolean isConnectedBFS(ArrayList<Edge>[] graph, int n, int start, int target) {
        boolean[] vis = new boolean[n + 1];
        Queue<Integer> q = new LinkedList<>();

        q.offer(start);
        vis[start] = true; 

        while (!q.isEmpty()) {
            int curr = q.poll();
            if (curr == target) {
                return true;
            }

            for (Edge e : graph[curr]) {
                if (!vis[e.dest]) {
                    vis[e.dest] = true;
                    q.offer(e.dest);
                }
            }
        }

        return false;
    }
}
