class Solution {
    public int[] getOrder(int[][] tasks) 
    {
        int tasksArr=tasks.length;
        int sortedTasks[][]=new int[tasksArr][];

        for(int counter=0;counter<tasks.length;counter++)
        {
            sortedTasks[counter]=new int[]{tasks[counter][0],tasks[counter][1],counter};
        }

        Arrays.sort(sortedTasks,(a,b)->Integer.compare(a[0],b[0]));


         PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) ->
            a[1] != b[1] ? a[1] - b[1] : a[2] - b[2]);
        int index=0,currTime=0;
        List<Integer> list=new ArrayList<>();
        while(index<tasksArr || !pq.isEmpty())
        {
            if(pq.size()==0 && currTime<sortedTasks[index][0])
            currTime=sortedTasks[index][0];

            while(index<tasksArr && sortedTasks[index][0]<=currTime)
            {
            pq.add(sortedTasks[index]);
            index++;
            }

            int[] priorityTask=pq.poll();
            list.add(priorityTask[2]);
            currTime+=priorityTask[1];            
        }

        int[] ans = new int[tasksArr];
        for (int j = 0; j < tasksArr; j++) ans[j] = list.get(j);
        return ans;

        
                
    }
}