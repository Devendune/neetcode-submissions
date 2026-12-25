/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) 
    {
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));
        int countRooms=1;
        
        if(intervals.size()==0)
        return 0;
        
        PriorityQueue<Integer> pq=new PriorityQueue<>();

        for(int counter=0;counter<intervals.size();counter++)
        {
            Interval interval=intervals.get(counter);

            if(pq.size()!=0 && interval.start>=pq.peek())
            {
            pq.poll();
            }
            pq.add(interval.end);
        }
        return pq.size();
    }
}
