class DSU{
    List<Integer>parent=new ArrayList<>();
    List<Integer>size=new ArrayList<>();

    DSU(int n){
        for(int i=0;i<=n;i++){
            parent.add(i);
            size.add(1);
        }
    }

    public int find(int node){
        if(node == parent.get(node)){
            return node;
        }

        int ulp=find(parent.get(node));
        parent.set(node,ulp);
        return ulp;
    }

    public void union(int x,int y){
        int ulx=find(x);
        int uly=find(y);

        if (ulx == uly) return;

        if(size.get(ulx)>size.get(uly)){
            parent.set(uly,ulx);
            size.set(ulx,size.get(ulx)+size.get(uly));
        }
        else{
            parent.set(ulx,uly);
            size.set(uly,size.get(ulx)+size.get(uly));
        }
    }
}
class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n=accounts.size();
      DSU ds=new DSU(accounts.size());

    HashMap<String,Integer>map=new HashMap<>();

    for(int i=0;i<n;i++){
        for(int j=1;j<accounts.get(i).size();j++){

            if(map.containsKey(accounts.get(i).get(j))){
                ds.union(i,map.get(accounts.get(i).get(j)));
            }else{
                map.put(accounts.get(i).get(j),i);
            }
        }
    }

        ArrayList<String>[] mergeMail=new ArrayList[n];

        for(int i=0;i<n;i++){
            mergeMail[i]=new ArrayList<>();
        }

        for(Map.Entry<String,Integer>it:map.entrySet()){
            int node=ds.find(it.getValue());
            String mail=it.getKey();
            mergeMail[node].add(mail);
        }

        List<List<String>>ans=new ArrayList<>();
        
        for(int i=0;i<n;i++){
            if(mergeMail[i].size()==0)continue;

            List<String>temp=new ArrayList<>();
            Collections.sort(mergeMail[i]);
            temp.add(accounts.get(i).get(0));
            for(String st: mergeMail[i]){
                temp.add(st);
            }
            ans.add(temp);
        }
        return ans;

    }
}