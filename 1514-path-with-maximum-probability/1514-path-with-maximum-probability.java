class Pair {
    int node;
    double prob;

    Pair(int node, double prob) {
        this.node = node;
        this.prob = prob;
    }
}

class Solution {
    public double maxProbability(int n, int[][] edges,
            double[] succProb, int start_node, int end_node) {

      
        List<List<Pair>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];
            double prob = succProb[i];

            adj.get(u).add(new Pair(v, prob));
            adj.get(v).add(new Pair(u, prob));
        }

      
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b.prob, a.prob)
        );

        double[] probability = new double[n];

        probability[start_node] = 1.0;

        pq.offer(new Pair(start_node, 1.0));

        while (!pq.isEmpty()) {

            Pair curr = pq.poll();

            int node = curr.node;
            double prob = curr.prob;

         
            if (prob < probability[node]) continue;

          
            if (node == end_node) return prob;

            for (Pair next : adj.get(node)) {

                int adjNode = next.node;
                double edgeProb = next.prob;

                double newProb = prob * edgeProb;

                if (newProb > probability[adjNode]) {

                    probability[adjNode] = newProb;

                    pq.offer(new Pair(adjNode, newProb));
                }
            }
        }

        return 0.0;
    }
}