class Solution {
    public int maxArea(int[] heights) {
        int i=0, j=heights.length-1;
        int area = 0;

        while(i<j){
            int L = heights[i];
            int R = heights[j];
            int min = Math.min(L,R);

            area = Math.max(area, min*(j-i));
            if(L<R) i++;
            else j--;
        }

        return area;
    }
}
