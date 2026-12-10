class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        int toBeRemoved = 0;

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[1],b[1]));

        int currEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            if (currEnd > intervals[i][0]) {
                toBeRemoved++;
            }
            else {
                currEnd = intervals[i][1];
            }

        }

        return toBeRemoved;

    }
}
