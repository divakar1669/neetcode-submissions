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
    public boolean canAttendMeetings(List<Interval> intervals) {

        Collections.sort(intervals , ( (x,y) -> (x.start == y.start ? x.end - y.end : x.start - y.start) ));

        

        int n = intervals.size() ;
        if(n<=1){
            return true;
        }
        int   s = intervals.get(0).start , e = intervals.get(0).end;

        for(int i=1;i<n;i++){
            int s2 = intervals.get(i).start , e2 = intervals.get(i).end;

            if(e>s2){
                return false;
            }
            s = s2;
            e = e2;

        }

        return true;

    }
}
