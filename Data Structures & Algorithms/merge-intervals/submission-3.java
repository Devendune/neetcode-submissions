class Solution {
    public int[][] merge(int[][] intervals) 
    {
        if (intervals.length == 0)
        return new int[0][];

        List<int[]>list=new ArrayList<>();
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));

        int startDay=intervals[0][0];
        int endDay=intervals[0][1];
        int counter=1;
        while(counter<intervals.length)
        {
            if(intervals[counter][0]<=endDay)
            {
              startDay=Math.min(startDay,intervals[counter][0]);
              endDay=Math.max(endDay,intervals[counter][1]);
            }
            else
            {
                list.add(new int[]{startDay,endDay});
                startDay=intervals[counter][0];
                endDay=intervals[counter][1];
            }
            counter++;
        }
        list.add(new int[]{startDay,endDay});
        return list.toArray(new int[list.size()][]);    
    }
}