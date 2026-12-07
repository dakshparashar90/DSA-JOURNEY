class DSU{
    int parent[];
    int size[];

    DSU(int n){
        parent=new int[n+1];
        size=new int[n+1];

        for(int i=1;i<=n;i++){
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
    public int[] findRedundantConnection(int[][] edges) {
        DSU ds=new DSU(edges.length);
        int ans[]=new int[2];
        for(int it[]:edges){
            int u=it[0];
            int v=it[1];

           
            if(ds.findParent(u)==ds.findParent(v)){
                ans[0]=u;
                ans[1]=v;
                break;
            }
            else{
                ds.union(u,v);
            }
        }

        return ans;
    }
}