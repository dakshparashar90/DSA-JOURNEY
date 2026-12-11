
class Solution {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {
        ArrayList<ArrayList<int[]>>adj=new ArrayList<>();

        for(int i=0;i<passingFees.length;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            int src=edges[i][0];
            int v=edges[i][1];
            int t=edges[i][2];

            adj.get(src).add(new int[]{v,t});
            adj.get(v).add(new int[]{src,t});
        }

         int[] minTime = new int[passingFees.length];
        Arrays.fill(minTime, Integer.MAX_VALUE);

        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->a[0]-b[0]);

        pq.add(new int[]{passingFees[0],0,0});
        while(!pq.isEmpty()){
            int arr[]=pq.poll();
            int fees=arr[0];
            int u=arr[1];
            int time=arr[2];

            if(u==passingFees.length-1){
                return fees;
            }

            for(int it[]:adj.get(u)){
                int v=it[0];
                int t=it[1];

                int tt=time+t;
                int pf=fees+passingFees[v];

                if(tt<=maxTime && tt<minTime[v]){

                    minTime[v]=tt;
                    pq.add(new int[]{pf,v,tt});
                }
            }
        }
        return -1;
    }
}