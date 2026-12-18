class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) 
    {
        int[] result=new int[n];
        int steps=0;
        Queue<int[]> queue=new LinkedList<>();
        List<List<int[]>> adjList=new ArrayList<>();
        Arrays.fill(result,Integer.MAX_VALUE);

        result[src]=0;
        queue.add(new int[]{src,0});
        for(int counter=0;counter<n;counter++)
        {
            List<int[]> list=new ArrayList<>();
            adjList.add(list);
        }

        for(int[] flight:flights)
        {
            adjList.get(flight[0]).add(new int[]{flight[1],flight[2]});
        }

        while(queue.size()!=0 && steps<=k)
        {
            int queueSize=queue.size();
            for(int counter=0;counter<queueSize;counter++)
            {
                int[] queueTop=queue.poll();
                int currNode=queueTop[0],currDist=queueTop[1];

                for(int[] child:adjList.get(currNode))
                {
                    if(result[child[0]]>currDist+child[1])
                    {
                        result[child[0]]=currDist+child[1];
                        queue.add(new int[]{child[0],result[child[0]]});
                    }
                }
            }
                steps++;
        }
        return result[dst]==Integer.MAX_VALUE ? -1 : result[dst]; 
    }
}