class Solution {

    int[] parent;
    int[] size;
    int components;

    public int find(int node) {

        if (parent[node] == node) {
            return node;
        }

        return parent[node] = find(parent[node]);
    }

    public void unionBySize(int u, int v) {

        int pu = find(u);
        int pv = find(v);

        if (pu == pv) return;

        if (size[pu] < size[pv]) {
            parent[pu] = pv;
            size[pv] += size[pu];
        } else {
            parent[pv] = pu;
            size[pu] += size[pv];
        }

        components--;
    }

    public int removeStones(int[][] stones) {

        int n = stones.length;

        parent = new int[n];
        size = new int[n];

        components = n;

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                if (stones[i][0] == stones[j][0] ||
                    stones[i][1] == stones[j][1]) {

                    unionBySize(i, j);
                }
            }
        }

        return n - components;
    }
}