class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        ArrayList<ArrayList<Integer>>list=new ArrayList<>();
        boolean vist[]=new boolean[edges.length+1];

        for(int i=0;i<=edges.length;i++){
            list.add(new ArrayList<>());
        }
        for(int it[]:edges){
            int u=it[0];
            int v=it[1];

            if(check(u,v,list,vist)){
                return it;
            }

            list.get(u).add(v);
            list.get(v).add(u);
        }
        return new int[]{};
    }

    boolean check(int src,int trg,ArrayList<ArrayList<Integer>>list,boolean v[]){
        if(src==trg)return true;

        v[src]=true;
        for(int i:list.get(src)){
            if(!v[i]){
                if(check(i,trg,list,v))return true;
            }
        }
        v[src]=false;
        return false;
    }
}