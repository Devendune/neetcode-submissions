class Solution {
    public int swimInWater(int[][] grid) 
    {
        int gridSize=grid.length;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        boolean[][] visited=new boolean[gridSize][gridSize];
        visited[0][0]=true;
        int[][] directions={{-1,0},{1,0},{0,1},{0,-1}};
        
        pq.add(new int[]{grid[0][0],0,0});
        while(pq.size()!=0)
        {
            int[] pqTop=pq.poll();
            int time=pqTop[0],currRow=pqTop[1],currCol=pqTop[2];
            
            if(currRow==gridSize-1 && currCol==gridSize-1)
            return time;

            for(int[] direction:directions)
            {
                int newRow=currRow+direction[0],newCol=currCol+direction[1];
                if(newRow<0 || newCol<0 || newRow>=gridSize || newCol>=gridSize || visited[newRow][newCol])
                continue;

                visited[newRow][newCol]=true;
                int nextTime=Math.max(grid[newRow][newCol],time);
                pq.add(new int[]{nextTime,newRow,newCol});
            }
        }
        return -1;
    }
}