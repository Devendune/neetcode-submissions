class Solution {
    public int minimumEffortPath(int[][] heights) {
        int rows=heights.length,cols=heights[0].length;
        int[][] result=new int[rows][cols];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[2]-b[2]);
        int[][] directions={{-1,0},{1,0},{0,1},{0,-1}};

        pq.add(new int[]{0,0,0});
        for(int[] res:result)
        Arrays.fill(res,Integer.MAX_VALUE);

        while(pq.size()!=0)
        {
            int[] pqTop=pq.poll();
            int currX=pqTop[0],currY=pqTop[1],dist=pqTop[2];

            if(currX==rows-1 && currY==cols-1)
            return dist;

            for(int[] direction:directions)
            {
                int newX=currX+direction[0];
                int newY=currY+direction[1];

                if(newX<0 || newY<0 || newX>=rows || newY>=cols)
                continue;

                int nextEffort=Math.max(dist,Math.abs(heights[newX][newY]-heights[currX][currY]));

                if(result[newX][newY]>nextEffort)
                {
                    result[newX][newY]=nextEffort;
                    pq.add(new int[]{newX,newY,nextEffort});
                }
            }
        }
        return -1;
    }
}