class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {

        // Build adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : dislikes) {

            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // 0 = unvisited
        // 1 = Group 1
        // -1 = Group 2
        int[] color = new int[n + 1];

        // Handle disconnected components
        for (int i = 1; i <= n; i++) {

            if (color[i] == 0) {

                Queue<Integer> q = new LinkedList<>();

                q.add(i);
                color[i] = 1;

                while (!q.isEmpty()) {

                    int node = q.poll();

                    for (int neighbor : adj.get(node)) {

                        // Same color = conflict
                        if (color[neighbor] == color[node]) {
                            return false;
                        }

                        // Unvisited neighbor
                        if (color[neighbor] == 0) {

                            color[neighbor] = -color[node];

                            q.add(neighbor);
                        }
                    }
                }
            }
        }

        return true;
    }
}