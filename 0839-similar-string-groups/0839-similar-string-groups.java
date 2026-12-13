class Solution {

    int[] parent;
    int[] size;

    public int numSimilarGroups(String[] strs) {

        int n = strs.length;

        parent = new int[n];
        size = new int[n];

        int groups = n;

        // Initially, every string is its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Compare every pair of strings
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (isSimilar(strs[i], strs[j])) {

                    if (union(i, j)) {
                        groups--;
                    }
                }
            }
        }

        return groups;
    }

    private boolean isSimilar(String a, String b) {

        int diff = 0;

        for (int i = 0; i < a.length(); i++) {

            if (a.charAt(i) != b.charAt(i)) {
                diff++;
            }

            if (diff > 2) {
                return false;
            }
        }

        return diff == 0 || diff == 2;
    }

    private int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    private boolean union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return false;
        }

        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];

        return true;
    }
}