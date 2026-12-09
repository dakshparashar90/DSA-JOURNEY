class DSU {

    int[] parent;
    int[] size;

    DSU(int n) {

        parent = new int[n];
        size = new int[n];

        for(int i=0;i<n;i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    int find(int node) {

        if(parent[node] == node)
            return node;

        return parent[node] = find(parent[node]);
    }

    void union(int u,int v) {

        int pu = find(u);
        int pv = find(v);

        if(pu == pv) return;

        if(size[pu] < size[pv]) {

            parent[pu] = pv;
            size[pv] += size[pu];

        } else {

            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }
}

class Solution {

    public int removeStones(int[][] stones) {

        int maxRow = 0;
        int maxCol = 0;

        for(int[] stone : stones) {

            maxRow = Math.max(maxRow, stone[0]);
            maxCol = Math.max(maxCol, stone[1]);
        }

        DSU ds = new DSU(maxRow + maxCol + 2);

        HashSet<Integer> nodes = new HashSet<>();

        for(int[] stone : stones) {

            int rowNode = stone[0];

            int colNode = stone[1] + maxRow + 1;

            ds.union(rowNode, colNode);

            nodes.add(rowNode);
            nodes.add(colNode);
        }

        int components = 0;

        for(int node : nodes) {

            if(ds.find(node) == node) {
                components++;
            }
        }

        return stones.length - components;
    }
}