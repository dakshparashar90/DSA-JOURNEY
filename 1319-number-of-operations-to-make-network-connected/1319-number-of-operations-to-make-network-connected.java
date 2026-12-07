


class DSU{
    int parent[];
    int size[];

    DSU(int n){
        parent=new int[n];
        size=new int[n];

        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
    }
    int findParent(int node){
        if(parent[node]==node){
            return node;
        }

        return parent[node]=findParent(parent[node]);
    }
      public void union(int u, int v){

        int pu = findParent(u);
        int pv = findParent(v);

        if(pu == pv){
            return;
        }

        if(size[pu] < size[pv]){
            parent[pu] = pv;
            size[pv] += size[pu];
        } else {
            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }
}
class Solution {
     public int makeConnected(int n, int[][] connections) {
        DSU ds=new DSU(n);
       
        int extra=0;
        for(int it[]:connections){
            int u=it[0];
            int v=it[1];

           
            if(ds.findParent(u)==ds.findParent(v)){
              extra++;
            }
            else{
                ds.union(u,v);
            }
        }

         int uconn=0;

        for(int i=0;i<n;i++){
            if(ds.findParent(i)==i){
                uconn++;
            }
        }

        if(extra>=uconn-1){
            return uconn-1; 
        }
        return -1;
    }

}