class Pair
{
    int node;
    int weight;

    Pair(int node,int weight)
    {
        this.node=node;
        this.weight=weight;
    }
}
class Solution 
{
    public int networkDelayTime(int[][] times, int n, int k) 
    {
        List<List<Pair>> adjList=new ArrayList<>();
        int[] result=new int[n+1];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[1]-b[1]);
        Arrays.fill(result,Integer.MAX_VALUE);

        result[k]=0;
        pq.add(new int[]{k,0});
        for(int counter=0;counter<n+1;counter++)
        {
            List<Pair> list=new ArrayList<>();
            adjList.add(list);
        }
        for(int[] time:times)
        {
            adjList.get(time[0]).add(new Pair(time[1],time[2]));
        }

        while(pq.size()!=0)
        {
            int[] pqTop=pq.poll();
            int node=pqTop[0];
            int currDist=pqTop[1];

            for(Pair pair:adjList.get(node))
            {
                int currNode=pair.node;
                int currWeight=pair.weight;
                if(result[currNode]>currDist+currWeight)
                {
                    result[currNode]=currDist+currWeight;
                    pq.add(new int[]{currNode,result[currNode]});
                }
            }
        }

        int minTime=0;
        for(int counter=1;counter<result.length;counter++)
        {
            minTime=Math.max(minTime,result[counter]);
        }

        return minTime==Integer.MAX_VALUE ? -1 : minTime;


    }
}