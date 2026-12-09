class Pair {
    int r;
    int c;
    int dist;

    Pair(int r, int c, int dist) {
        this.r = r;
        this.c = c;
        this.dist = dist;
    }
}

class Solution {
    public int maximumSafenessFactor(List<List<Integer>> grid) {

        int n = grid.size();
        int m = grid.get(0).size();

        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};

        int[][] nearest = new int[n][m];

        Queue<int[]> q = new LinkedList<>();

        // ye h  multi-source bfS

        for (int i = 0; i < n; i++) {
            Arrays.fill(nearest[i], -1);

            for (int j = 0; j < m; j++) {

                if (grid.get(i).get(j) == 1) {
                    q.add(new int[]{i, j});
                    nearest[i][j] = 0;
                }
            }
        }

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

            for (int[] it : dir) {

                int nr = r + it[0];
                int nc = c + it[1];

                if (nr < 0 || nc < 0 ||
                    nr >= n || nc >= m) continue;

                if (nearest[nr][nc] == -1) {

                    nearest[nr][nc] = nearest[r][c] + 1;

                    q.add(new int[]{nr, nc});
                }
            }
        }

       

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(b.dist, a.dist)
        );

        int[][] dis = new int[n][m];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dis[i], -1);
        }

        dis[0][0] = nearest[0][0];

        pq.add(new Pair(0, 0, dis[0][0]));

        while (!pq.isEmpty()) {

            Pair p = pq.poll();

            int row = p.r;
            int col = p.c;
            int di = p.dist;

            if (di < dis[row][col]) continue;

            if (row == n-1 && col == m-1) {
                return di;
            }

            for (int[] it : dir) {

                int nr = row + it[0];
                int nc = col + it[1];

                if (nr < 0 || nc < 0 ||
                    nr >= n || nc >= m) continue;

                int newSafeness = Math.min(
                    di, nearest[nr][nc]
                );

                if (newSafeness > dis[nr][nc]) {

                    dis[nr][nc] = newSafeness;

                    pq.add(new Pair(nr, nc, newSafeness));
                }
            }
        }

        return 0;
    }
}

// class Pair {
//     int r;
//     int c;
//     int dist;

//     Pair(int r, int c, int dist) {
//         this.r = r;
//         this.c = c;
//         this.dist = dist;
//     }
// }

// class Solution {

//     public int maximumSafenessFactor(List<List<Integer>> grid) {

//         int n = grid.size();
//         int m = grid.get(0).size();

//         ArrayList<int[]> list = new ArrayList<>();

//         PriorityQueue<Pair> pq = new PriorityQueue<>(
//             (a, b) -> Integer.compare(b.dist, a.dist)
//         );

    
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {

//                 if (grid.get(i).get(j) == 1) {
//                     list.add(new int[]{i, j});
//                 }
//             }
//         }

//         int[][] dis = new int[n][m];

//         for (int i = 0; i < n; i++) {
//             Arrays.fill(dis[i], -1);
//         }

     
//         int minDist = Integer.MAX_VALUE;

//         for (int[] arr : list) {

//             int x = arr[0];
//             int y = arr[1];

//             int d = Math.abs(0-x) + Math.abs(0-y);

//             minDist = Math.min(minDist, d);
//         }

//         dis[0][0] = minDist;

//         pq.add(new Pair(0, 0, dis[0][0]));

//         int[][] dir = {
//             {1, 0}, {-1, 0},
//             {0, 1}, {0, -1}
//         };

//         while (!pq.isEmpty()) {

//             Pair p = pq.poll();

//             int row = p.r;
//             int col = p.c;
//             int di = p.dist;

          
//             if (di < dis[row][col]) continue;

           
//             if (row == n-1 && col == m-1) {
//                 return di;
//             }

//             for (int[] it : dir) {

//                 int nr = row + it[0];
//                 int nc = col + it[1];

//                 if (nr < 0 || nc < 0 ||
//                     nr >= n || nc >= m) {
//                     continue;
//                 }

//                 int nearestThief = Integer.MAX_VALUE;

//                 for (int[] arr : list) {

//                     int x = arr[0];
//                     int y = arr[1];

//                     int d = Math.abs(nr-x)
//                           + Math.abs(nc-y);

//                     nearestThief = Math.min(nearestThief, d);
//                 }

              
//                 int newSafeness = Math.min(di, nearestThief);

//                 if (newSafeness > dis[nr][nc]) {

//                     dis[nr][nc] = newSafeness;

//                     pq.add(new Pair(nr, nc, newSafeness));
//                 }
//             }
//         }

//         return 0;
//     }
// }