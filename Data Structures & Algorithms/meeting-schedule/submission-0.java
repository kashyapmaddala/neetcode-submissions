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
        Comparator<Interval> comp = (s1, s2) -> s1.start - s2.start;
        Collections.sort(intervals, comp);
        for (int i = 0; i < intervals.size() - 1; i++) {
            Interval first = intervals.get(i);
            Interval second = intervals.get(i+1);
            if (second.start < first.end) {
                return false;
            }
        }
        return true;
    }
}
