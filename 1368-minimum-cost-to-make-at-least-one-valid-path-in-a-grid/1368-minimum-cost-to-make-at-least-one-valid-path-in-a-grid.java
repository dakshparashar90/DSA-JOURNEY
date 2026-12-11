class Solution {
    public int minCost(int[][] grid) {
        int n=grid.length;
        int m =grid[0].length;

        Deque<int[]>dq=new ArrayDeque<>();
        int dup[][]=new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dup[i],Integer.MAX_VALUE);
        }
        dup[0][0]=0;

        int dir[][] = {{0,1},{0,-1},{1,0},{-1,0}};

        dq.addFirst(new int[]{0,0});
        while(!dq.isEmpty()){
            int arr[]=dq.poll();
            int r=arr[0];
            int c=arr[1];
            int cost=dup[r][c];

         for (int k = 0; k < 4; k++) {

                int nr = r+ dir[k][0];
                int nc = c + dir[k][1];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m) {

                    int weight = 1;

                    if (grid[r][c] == k + 1) {
                        weight = 0;
                    }

                    if(cost+weight<dup[nr][nc]){
                        dup[nr][nc]=weight+cost;

                        if(weight==1){
                            dq.addLast(new int[]{nr,nc});
                        }
                        else{
                              dq.addFirst(new int[]{nr,nc});
                        }
                    }
                }
          }
        }
          return dup[n-1][m-1];
    }
}