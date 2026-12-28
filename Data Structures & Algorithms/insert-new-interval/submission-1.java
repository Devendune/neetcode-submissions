class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) 
    {
        int intervalsLength=intervals.length;
        List<int[]> list=new ArrayList<>();

        if(intervals.length==0)
        {
            list.add(newInterval);
            return list.toArray(new int[list.size()][]);
        }

        int start=newInterval[0],end=newInterval[1],counter=0;
        while(counter<intervals.length)
        {
            if(intervals[counter][1]<newInterval[0])
            {
                list.add(new int[]{intervals[counter][0],intervals[counter][1]});
                counter++;
            }
            else
            break;
        }

        while(counter<intervals.length && end>=intervals[counter][0])
        {
            start=Math.min(start,intervals[counter][0]);
            end=Math.max(end,intervals[counter][1]);
            counter++;
        }
        list.add(new int[]{start,end});
        while(counter<intervals.length)
        {
         list.add(new int[]{intervals[counter][0],intervals[counter][1]});
         counter++;
        }

        return list.toArray(new int[list.size()][]);







        
    }
}