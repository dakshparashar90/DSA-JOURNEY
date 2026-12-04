class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int indeg[] =new int[numCourses];
        ArrayList<ArrayList<Integer>>adj= new ArrayList<>();
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int arr[]:prerequisites){
            int u=arr[0];
            int v=arr[1];

            adj.get(v).add(u);
            indeg[u]++;
        }

        for(int i=0;i<numCourses;i++){
            if(indeg[i]==0){
                q.add(i);
              
            }
        }

      int count=0;

        while(!q.isEmpty()){
            int num=q.poll();

           count++;

            for(int i:adj.get(num)){
                
                indeg[i]--;
                if(indeg[i]==0){
                    q.add(i);
                }
            }
        }

        return count==numCourses;
    }
}