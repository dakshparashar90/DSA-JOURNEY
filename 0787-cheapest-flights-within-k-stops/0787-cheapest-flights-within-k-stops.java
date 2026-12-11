class Solution {
    public int findCheapestPrice(
        int n, int[][] flights, int src, int dst, int k
    ) {

        // SC: O(N)
        int[] dist = new int[n];

        // TC: O(N)
        Arrays.fill(dist, Integer.MAX_VALUE);

        // TC: O(1)
        dist[src] = 0;

        // TC: O(K+1) rounds
        // K stops allow K+1 flights
        for (int i = 0; i <= k; i++) {

            // TC: O(N) per round
            // SC: O(N)
            int[] temp = dist.clone();

            // TC: O(E) per round
            for (int[] arr : flights) {

                int u = arr[0];
                int v = arr[1];
                int w = arr[2];

                // TC: O(1)
                if (dist[u] == Integer.MAX_VALUE)
                    continue;

                // TC: O(1)
                if (dist[u] + w < temp[v]) {
                    temp[v] = dist[u] + w;
                }
            }

            // TC: O(1) - reference assignment
            dist = temp;
        }

        return dist[dst] == Integer.MAX_VALUE
            ? -1 : dist[dst];
    }
}

// TIME COMPLEXITY:

// Initialization: O(N)
// Outer loop: K+1 rounds
// Cloning per round: O(N)
// Edge traversal per round: O(E)

// Total TC: O(N + (K+1)*(N+E))


// SPACE COMPLEXITY:

// dist array: O(N)
// temp array: O(N)
// Variables: O(1)

// Total SC: O(N)