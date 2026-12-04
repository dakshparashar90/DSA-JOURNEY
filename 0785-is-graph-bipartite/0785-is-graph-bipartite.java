class Solution {
    public boolean isBipartite(int[][] graph) {

        int col[] = new int[graph.length];
        Arrays.fill(col, -1);

        Queue<Integer> qq = new LinkedList<>();
       
        for (int j = 0; j < graph.length; j++) {
            if (col[j] == -1) {
                 qq.add(j);
                 col[j] = 1;
                while (!qq.isEmpty()) {
                    int nn = qq.poll();
                    int c = col[nn];
                    for (int i : graph[nn]) {

                        if (col[i] != -1 && col[i] == c) {
                            return false;
                        }
                        if (col[i] == -1) {
                            col[i] = c == 1 ? 2 : 1;
                            qq.add(i);
                        }

                    }
                }
            }
        }
        return true;

    }
}