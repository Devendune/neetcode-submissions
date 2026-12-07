class Solution {
    public int eraseOverlapIntervals(int[][] intervals) 
    {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        int countRemovals=0,minEnd=intervals[0][1];

        for(int counter=1;counter<intervals.length;counter++)
        {
            int currentStart=intervals[counter][0];

            if(minEnd>currentStart)
            countRemovals++;

            else
            minEnd=Math.max(minEnd,intervals[counter][1]);
        }
        return countRemovals;
    }
}