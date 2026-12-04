class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {

        int[] state = new int[graph.length];
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < graph.length; i++) {
            if (dfs(i, graph, state)) {
                list.add(i);
            }
        }

        return list;
    }

    public boolean dfs(int node, int[][] graph, int[] state) {

        if (state[node] == 1) return false;

        if (state[node] == 2) return true;

        state[node] = 1;

        for (int it : graph[node]) {
            if (!dfs(it, graph, state)) {
                return false;
            }
        }

        state[node] = 2;

        return true;
    }
}