class Solution {
    public int maxArea(int[] heights) {
        int water = -1;
        int left = 0;
        int right = heights.length-1;

        while(left<right){
            water = Math.max(water, Math.min(heights[left],heights[right])*(right-left));
            if(heights[left]<heights[right]) left++;
            else right--;
        }

        return water;
    }
}
