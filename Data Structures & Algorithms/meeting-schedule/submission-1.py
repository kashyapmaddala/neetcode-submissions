"""
Definition of Interval:
class Interval(object):
    def __init__(self, start, end):
        self.start = start
        self.end = end
"""

class Solution:
    def canAttendMeetings(self, intervals: List[Interval]) -> bool:
        intervals.sort(key=lambda item: item.start)
        for i in range(len(intervals) - 1):
            curr = intervals[i]
            next_int = intervals[i+1]
            if curr.end > next_int.start:
                return False


        return True