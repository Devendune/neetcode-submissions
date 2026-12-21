class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) 
    {
        List<List<Integer>> adjList=new ArrayList<>();
        int[] indegree=new int[numCourses];
        Queue<Integer> queue=new LinkedList<>();
        List<Integer> ans=new ArrayList<>();

        for(int counter=0;counter<numCourses;counter++)
        {
            List<Integer> list=new ArrayList<>();
            adjList.add(list);
        }

        for(int[] arr: prerequisites)
        {
            adjList.get(arr[1]).add(arr[0]);
            indegree[arr[0]]++;
        }

        for(int counter=0;counter<numCourses;counter++)
        {
            if(indegree[counter]==0)
            queue.add(counter);
        }

        while(queue.size()!=0)
        {
            int queueTop=queue.poll();
            ans.add(queueTop);

            for(int val:adjList.get(queueTop))
            {
                indegree[val]--;
                if(indegree[val]==0)
                queue.add(val);
            }
        }

        int[] finalAns=new int[ans.size()];
        for(int counter=0;counter<ans.size();counter++)
        {
            finalAns[counter]=ans.get(counter);
        }

        if (ans.size() != numCourses) return new int[0];   // cycle: no valid order
        return finalAns;
    }
}