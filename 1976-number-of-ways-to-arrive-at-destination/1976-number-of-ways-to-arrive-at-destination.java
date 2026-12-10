class Path{
    long dis;
    int node;

    Path(long dis,int node){
        this.dis=dis;
        this.node=node;
    }
}
class Solution {
    public int countPaths(int n, int[][] roads) {
        ArrayList<ArrayList<int[]>>adj=new ArrayList<>();
        PriorityQueue<Path>pq=new PriorityQueue<>((a,b)->Long.compare(a.dis,b.dis));
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int it[]:roads){
            int arr[]=it;
            int u=arr[0];
            int v=arr[1];
            int dis=arr[2];


            adj.get(u).add(new int[]{v,dis});
            adj.get(v).add(new int[]{u,dis});

        }

        int way[]=new int[n];
        long dis[]=new long[n];
        Arrays.fill(dis,Long.MAX_VALUE);
        way[0]=1;
        dis[0]=0;

        int mod=(int)1e9+7;

        pq.add(new Path(0,0));
        while(!pq.isEmpty()){
            Path pp=pq.poll();
            long dist=pp.dis;
            int nodeNo=pp.node;

            for(int it[]:adj.get(nodeNo)){
                int newNode=it[0];
                long newDis=it[1];

                if(dist+newDis<dis[newNode]){
                    dis[newNode]=dist+newDis;
                    way[newNode]=way[nodeNo];
                    pq.add(new Path(dist+newDis,newNode));
                }
                else if(dist+newDis==dis[newNode]){
                        way[newNode]=(way[nodeNo]+way[newNode])%mod;
                }

            }

        }
        return way[n-1];
    }
}