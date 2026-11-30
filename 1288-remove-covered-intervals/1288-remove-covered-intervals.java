class Solution {
    public int removeCoveredIntervals(int[][] intervals) {
        Arrays.sort(intervals, (x, y) -> x[0] == y[0] ? Integer.compare(y[1], x[1]) : Integer.compare(x[0], y[0]));

    int start1=intervals[0][0];
    int end1=intervals[0][1];
    int count=intervals.length;
    for(int i=1;i<intervals.length;i++){
        int start2=intervals[i][0];
        int end2=intervals[i][1];
        if(end1>=end2){
            count--;

        }
        else{
        start1=start2;
        end1=end2;
        }

    }
    return count;

        
    }
}