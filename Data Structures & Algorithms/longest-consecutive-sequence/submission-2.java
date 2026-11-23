class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0) return 0;
        Arrays.sort(nums);
        int length = 1;
        int temp = 1;

        for(int i=1; i<nums.length; i++){
            if(nums[i]-nums[i-1]==0) continue;
            if(nums[i]-nums[i-1]==1) temp++;
            else temp = 1;
            length = Math.max(length,temp);
        }

        return length;
    }
}
