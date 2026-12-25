class Solution:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        intervals.sort(key= lambda item: item[0])
        print(intervals)

        res = []
        prev = None
        for interval in intervals:
            if prev is not None and interval[0] <= prev[1]:
                prev[1] = max(prev[1], interval[1])
            else:
                if prev is not None:
                    res.append(prev)
                prev = interval

        res.append(prev)
        return res