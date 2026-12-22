class Solution 
{
    private void dfs(List<List<Integer>> adjList,int node,boolean[] visited)
    {
        visited[node]=true;
        for(int val:adjList.get(node))
        {
            if(visited[val]==false)
            dfs(adjList,val,visited);
        }
    }
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) 
    {
        boolean[][] dfsArr=new boolean[numCourses][numCourses];
        List<List<Integer>> adjList=new ArrayList<>();
        List<Integer> ans=new ArrayList<>();
        List<Boolean> queryAnsList=new ArrayList<>();

        for(int counter=0;counter<numCourses;counter++)
        {
            List<Integer> list=new ArrayList<>();
            adjList.add(list);
        }

        for(int[] arr: prerequisites)
        {
            adjList.get(arr[0]).add(arr[1]);
        }

        for(int counter=0;counter<numCourses;counter++)
        {
            boolean[] visited=new boolean[numCourses];
            dfs(adjList,counter,visited);
            dfsArr[counter]=visited;
        }

        for(int[] query:queries)
        {
            queryAnsList.add(dfsArr[query[0]][query[1]]);
        }
        return queryAnsList;
    }
}