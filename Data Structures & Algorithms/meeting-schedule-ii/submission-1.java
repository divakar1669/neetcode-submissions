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
    public int minMeetingRooms(List<Interval> intervals) {


        int rooms =0 , max =0;

        List<Integer> list = new ArrayList<>();

        // Collections.sort(intervals ,(
        //     (x,y)->(x.start  == y.start ) ? x.end - y .end : x.start  - y.start )
        // );


        for(Interval i  : intervals){
            int start = i.start , end = i.end;
            list.add(start);
            list.add(-1*end);
        }



        // System.out.println(list);
        Collections.sort(list , 
            (x,y)->(Math.abs(x) == Math.abs(y)) ?  x - y : Math.abs(x) - Math.abs(y)
        );
        // System.out.println(list);


        for(int i : list){
            rooms+= (i>=0) ? 1 : -1;
            // System.out.println(rooms);
            max=Math.max(max,rooms);
        }

        return max;


    }
}
