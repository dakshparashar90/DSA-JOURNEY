class Pair{
    int dis;
    int node;
    int step;
    Pair(int dis, int node,int step){
        this.dis=dis;
        this.node=node;
        this.step=step;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

         ArrayList<ArrayList<int[]>>adj=new ArrayList<>();
         for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
         }   
         for(int arr[]:flights){
            int u=arr[0];
            int v=arr[1];
            int w=arr[2];

            adj.get(u).add(new int[]{v,w});
         }

        Queue<Pair>pq=new LinkedList<>();
        pq.add(new Pair(0,src,0));
        int vist[]=new int[n];
        Arrays.fill(vist,Integer.MAX_VALUE);
        vist[src]=0;
        while(!pq.isEmpty()){
            Pair p=pq.poll();
            int nn=p.node;
            int ww=p.dis;
            int st=p.step;

            if(st>k)continue;

            for(int arr[]:adj.get(nn)){
                int nn2=arr[0];
                int ww2=arr[1]+ww;
                int st2=st+1;

                if(ww2<vist[nn2]){
                    vist[nn2]=ww2;
                    pq.add(new Pair(ww2,nn2,st2));
                }
            }


        }
        return vist[dst]==Integer.MAX_VALUE?-1:vist[dst];

    }
}