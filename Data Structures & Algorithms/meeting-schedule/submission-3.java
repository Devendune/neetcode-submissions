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
    public boolean canAttendMeetings(List<Interval> intervals) 
    {
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        for(int counter=0;counter<intervals.size()-1;counter++)
        {
            Interval firstInterval=intervals.get(counter);
            Interval secondInterval=intervals.get(counter+1);

            if(firstInterval.end>secondInterval.start)
            return false;
        }
        return true;
    }
}
