class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]>queue=new LinkedList<>();
        int m=grid.length;
        int n=grid[0].length;
        int fresh=0;
        int[][] vis=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    vis[i][j]=1;
                    queue.offer(new int[]{i,j});
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        if(fresh==0){
            return 0;
        }
        int ans=0;
        int[] dr={-1,0,1,0};
        int[] dc={0,1,0,-1};
        while(!queue.isEmpty())
        {
            ans++;
            int size = queue.size();
            for(int k=0;k<size;k++)
            {
            int[] curr=queue.poll();
            for(int i=0;i<4;i++){
                int nr=curr[0]+dr[i];
                int nc=curr[1]+dc[i];
                if(nr>=0&&nr<m&&nc>=0&&nc<n&&grid[nr][nc]==1&&vis[nr][nc]==0)
                    {
                        vis[nr][nc]=1;
                        fresh--;
                        queue.offer(new int[]{nr,nc});
                    }
                }
            }
        }
        return fresh==0?ans-1:-1;
    }
}